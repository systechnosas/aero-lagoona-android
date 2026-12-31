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

## Optional Aero Lagoona Touch (0.1.0)
For users who can view their library only using Firefox's own desktop-site mode:
- Leave the base Aero Lagoona Web theme installed.
- Enable Desktop site in Firefox, then open [Install Aero Lagoona Touch](https://raw.githubusercontent.com/systechnosas/aero-lagoona-android/main/web/aero-lagoona-touch.user.css).
- This independent CSS add-on matches desktop grid containers on portrait touchscreens. It gives the native library and main content a two-column layout, moves the open right panel into its own scrollable lower row, enlarges native controls, and adds a neon rim. Use Spotify's own library expand/collapse and right-panel close controls. Adjust available width in Stylus if necessary.
- No change to the mobile web player's library availability. No spoofing, unlocking or rewriting requests. Disable only Touch if any layout or control becomes unusable. The base theme remains installed.
- Experimental: CSS scope and safety checks passed; an automated generic layout fixture is included for later validation (the local browser executable was unavailable). Real mobile web-player behavior requires device testing. It is not a new Spotify client.
