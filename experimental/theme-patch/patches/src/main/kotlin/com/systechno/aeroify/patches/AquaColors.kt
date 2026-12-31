// SPDX-License-Identifier: GPL-3.0-only
package com.systechno.aeroify.patches

import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import javax.xml.parsers.DocumentBuilderFactory
import javax.xml.transform.TransformerFactory
import javax.xml.transform.dom.DOMSource
import javax.xml.transform.stream.StreamResult
import org.w3c.dom.Element
import org.w3c.dom.Node

internal object AquaColors {
    // A deliberately small list of public, audited color resource names.
    // Aero Lagoona Aqua palette, SYSTECHNO. Keep status/alert colors and opacity unchanged.
    internal val palette = linkedMapOf(
        "gray_7" to "082A45",
        "gray_10" to "0B324B",
        "dark_base_background_base" to "082A45",
        "sthlm_blk" to "082A45",
        "dark_base_background_elevated_base" to "0D3B55",
        "bg_page_bottom_sheet_color" to "0D3B55",
        "context_menu_option_bg" to "0D3B55",
        "gray_15" to "134A67",
        "gray_layer" to "134A67",
        "merch_card_background" to "134A67",
        "dark_base_background_highlight" to "1B5570",
        "dark_base_background_elevated_highlight" to "21617D",
        "dark_base_text_base" to "FFFFFF",
        "dark_base_essential_base" to "FFFFFF",
        "dark_base_text_subdued" to "DAF3FF",
        "gray_70" to "DAF3FF",
        "dark_base_essential_subdued" to "DAF3FF",
        "dark_brightaccent_background_base" to "54DCEB",
        "dark_brightaccent_background_highlight" to "77EFF7",
        "dark_brightaccent_background_press" to "77EFF7",
        "dark_base_text_brightaccent" to "54DCEB",
        "dark_base_essential_brightaccent" to "54DCEB",
        "dark_appframe_essential_brightaccent" to "54DCEB",
        "dark_appframe_text_brightaccent" to "54DCEB",
        "dark_inverteddark_essential_brightaccent" to "54DCEB",
        "dark_inverteddark_text_brightaccent" to "54DCEB",
        "dark_mutedaccent_essential_brightaccent" to "54DCEB",
        "dark_mutedaccent_text_brightaccent" to "54DCEB",
        "gray_20" to "20596F",
    )
    private val hex = Regex("^#[0-9A-Fa-f]{3,8}$")

    internal fun rewrite(input: ByteArray): ByteArray {
        // The decoder's input should be plain UTF-8 resource XML.
        val source = input.toString(Charsets.UTF_8)
        require(!source.contains("<!DOCTYPE", ignoreCase = true) &&
            !source.contains("<!ENTITY", ignoreCase = true)) { "DTD and custom entities are unsupported." }
        require(!source.contains('\u0000')) { "Only UTF-8 XML is supported." }
        val doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
            .parse(ByteArrayInputStream(input))
        val root = doc.documentElement
        require(root.tagName == "resources") { "Expected resources XML." }

        val targets = linkedMapOf<String, Element>()
        for (i in 0 until root.childNodes.length) {
            val n = root.childNodes.item(i)
            if (n !is Element) continue
            val isColor = n.tagName == "color" ||
                (n.tagName == "item" && n.getAttribute("type") == "color")
            if (!isColor) continue
            val name = n.getAttribute("name")
            if (name !in palette) continue
            require(name !in targets) { "Duplicate color: $name" }
            targets[name] = n
        }
        require(targets.keys == palette.keys) {
            "Missing colors: ${palette.keys - targets.keys}"
        }
        // Compute every replacement before changing a node. Do not resolve or overwrite aliases.
        val updates = targets.mapValues { (name, element) ->
            require((0 until element.childNodes.length).none {
                element.childNodes.item(it).nodeType == Node.ELEMENT_NODE
            }) { "Nonliteral color: $name" }
            val value = element.textContent.trim()
            require(hex.matches(value)) { "Nonliteral color: $name" }
            val alpha = when (value.length) {
                4, 7 -> "FF" // #RGB or #RRGGBB
                5 -> value[1].toString().repeat(2) // #ARGB
                9 -> value.substring(1, 3) // #AARRGGBB
                else -> error("Unsupported color format: $name")
            }.uppercase()
            "#$alpha${palette.getValue(name)}"
        }
        updates.forEach { (name, value) -> targets.getValue(name).textContent = value }
        return ByteArrayOutputStream().use { out ->
            TransformerFactory.newInstance().newTransformer()
                .transform(DOMSource(doc), StreamResult(out))
            out.toByteArray()
        }
    }
}
