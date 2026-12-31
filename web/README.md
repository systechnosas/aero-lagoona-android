# Aero Lagoona Web 0.2.0 (experimental)

Original Aero Lagoona color palette and wallpaper, adapted for the official web player using Stylus. No modified Spotify APK, injected JavaScript, account integration or playback alterations.

## Install (Android and desktop)
1. Install Firefox and the official Stylus add-on.
2. Open https://open.spotify.com/ and first verify normal playback.
3. Open [Install Aero Lagoona Web](https://raw.githubusercontent.com/systechnosas/aero-lagoona-android/main/web/aero-lagoona.user.css) with the same browser. Stylus should offer installation of this UserCSS. If needed, open Stylus and import the stylesheet from its editor/manager.
4. Install and return to Spotify Web. Reload if needed.
5. Test playback, navigation, playlists, adverts and normal account limitations. If anything is broken, disable the style from Stylus and reload.

## Version 0.2.0
The 0.1.0 test displayed the color theme and the user confirmed normal playback on Firefox Android. This revision aligns the embedded wallpaper directly on the web player shell and main panel, removes duplicated tint in inner structural shells and adds an independently customizable lime neon rim. Actual display and playback on 0.2.0 remain to be validated. Existing custom opacity settings can be adjusted to 48% for a brighter scene.

## Customize
Open the settings of the installed UserCSS in Stylus. Choose an accent color, base color, text colors, panel opacity, or a custom wallpaper CSS URL such as `url("https://example.org/your-image.jpg")`. Leave `none` to use the original embedded wallpaper. The built-in wallpaper is a compressed copy of the original SYSTECHNO asset and needs no external download. Remote custom wallpapers are subject to web-player CSP and their host's policies.

This release intentionally does not modify navigation geometry or try to simulate the Android app. Spotify's changing web markup, browser and device differences may cause partial styling. Tested only for CSS structure, not against a logged-in live web player. The original mobile theme and experimental native patch are unchanged.

Independent community theme, not affiliated with Spotify. No account/subscription limitations, advertising, DRM or other protection mechanisms are changed.
