// SPDX-License-Identifier: GPL-3.0-only
package com.systechno.aeroify.patches

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import javax.xml.parsers.DocumentBuilderFactory
import org.w3c.dom.Element
import java.io.ByteArrayInputStream

class AquaColorsTest {
    private fun fixture(skip: String? = null, alias: String? = null, duplicate: Boolean = false): String {
        val entries = AquaColors.palette.keys.filter { it != skip }.mapIndexed { i, name ->
            val value = if (name == alias) "@color/unchanged" else if (i == 0) "#80123456" else "#123456"
            if (i % 2 == 0) "<color name=\"$name\">$value</color>"
            else "<item type=\"color\" name=\"$name\">$value</item>"
        }.joinToString("\n")
        return "<resources>\n$entries\n" +
            (if (duplicate) "<color name=\"gray_7\">#111111</color>" else "") +
            "<color name=\"dark_negative_background_base\">#ABCDEF</color>" +
            "<color name=\"dark_positive_background_base\">#123ABC</color>" +
            "<color name=\"unchanged\">#654321</color>" +
            "<color name=\"alias\">@color/unchanged</color>" +
            "<string name=\"sentinel\">untouched &amp; safe</string></resources>"
    }
    private fun nodes(data: ByteArray): Map<String, String> {
        val root = DocumentBuilderFactory.newInstance().newDocumentBuilder()
            .parse(ByteArrayInputStream(data)).documentElement
        return (0 until root.childNodes.length).mapNotNull { root.childNodes.item(it) as? Element }
            .associate { it.getAttribute("name") to it.textContent }
    }
    @Test fun onlyAllowlistedValuesChange() {
        val original = fixture().toByteArray()
        val before = nodes(original)
        val after = nodes(AquaColors.rewrite(original))
        assertEquals(before.keys, after.keys)
        assertEquals(29, AquaColors.palette.size)
        AquaColors.palette.forEach { (name, color) ->
            assertEquals("#${if (name == "gray_7") "80" else "FF"}$color", after[name])
        }
        assertEquals(before.filterKeys { it !in AquaColors.palette }, after.filterKeys { it !in AquaColors.palette })
    }
    @Test fun missingFails() {
        assertThrows(IllegalArgumentException::class.java) { AquaColors.rewrite(fixture(skip = "gray_7").toByteArray()) }
    }
    @Test fun duplicateFails() {
        assertThrows(IllegalArgumentException::class.java) { AquaColors.rewrite(fixture(duplicate = true).toByteArray()) }
    }
    @Test fun aliasFails() {
        assertThrows(IllegalArgumentException::class.java) { AquaColors.rewrite(fixture(alias = "gray_7").toByteArray()) }
    }
    @Test fun dtdFails() {
        assertThrows(IllegalArgumentException::class.java) {
            AquaColors.rewrite(("<!DOCTYPE resources [<!ENTITY injected SYSTEM 'file:///etc/passwd'>]>" + fixture()).toByteArray())
        }
    }
}
