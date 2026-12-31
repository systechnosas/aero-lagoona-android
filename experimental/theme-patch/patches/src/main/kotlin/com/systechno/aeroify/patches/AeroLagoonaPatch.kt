// SPDX-License-Identifier: GPL-3.0-only
package com.systechno.aeroify.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.SupportedAbi
import app.morphe.patcher.patch.resourcePatch

/**
 * Standalone experiment. No bytecode patches, extensions, playback, account,
 * permissions, network, ads, subscription or signature modifications.
 */
@Suppress("unused", "DEPRECATION")
val aeroLagoonaAquaPatch = resourcePatch(
    name = "Aero Lagoona Aqua (experimental)",
    description = "Static Aqua colors only, for Spotify 9.2.10.3040 ARM64. No wallpaper or settings integration. Playback is unverified.",
    default = false,
) {
    compatibleWith(
        Compatibility(
            name = "Spotify",
            packageName = "com.spotify.music",
            apkFileType = ApkFileType.APKM,
            appIconColor = 0x54DCEB,
            targets = listOf(AppTarget(
                version = "9.2.10.3040",
                versionCodes = mapOf(SupportedAbi.ARM64_V8A to 149705504),
                isExperimental = true,
            )),
        )
    )
    execute {
        // Keep this guard even if the manager allows a user to override its compatibility warnings.
        require(packageMetadata.packageName == "com.spotify.music" &&
            packageMetadata.versionName == "9.2.10.3040" &&
            packageMetadata.versionCode == "149705504") {
            "Unsupported Spotify version. Expected 9.2.10.3040 / 149705504."
        }
        val colors = get("res/values/colors.xml")
        // Validate and transform entirely in memory first. A failed check never writes.
        val replacement = AquaColors.rewrite(colors.readBytes())
        colors.writeBytes(replacement)
    }
}
