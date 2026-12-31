# Aeroify Theme Patch 0.1.0 — experimental

SYSTECHNO · Aero Lagoona Aqua

This is a **standalone resource-only patch**, not an APK, not a media player and not a Spotify subscription modification. Original Aero Lagoona palette, with 29 statically selected color resources audited against the supplied stock Spotify 9.2.10.3040 ARM64 (version code 149705504). The target is explicitly experimental; playback has not been validated.

- Only res/values/colors.xml is edited by this patch. The transformer validates every target, refuses missing, duplicate or nonliteral resources, preserves alpha, and does not modify the original input.
- No bytecode hooks, Spotify settings menu, injected extension, background image or neon frame yet. Hard-coded and Compose colors may remain unchanged. Stock positive/negative and notification resources are not selected.
- No changes to authentication, ads, subscription, playback, permissions or integrity checks. Repacking generally changes the APK signature; Spotify may reject it even if changes are cosmetic. Do not attempt to circumvent that.
- No proprietary Spotify package or user data is stored here. No APK is supplied or redistributed.

## Build
Install JDK 21 and Gradle 9.9.4, then run from this directory:
    
    gradle :patches:test :patches:buildAndroid --no-daemon
    python3 verify_bundle.py

GitHub Actions performs the build and publishes a downloadable build artifact.

## Test (only after a successful build)
Use a compatible current Morphe Manager that supports Morphe Patcher 2.9.2 bundles and split input. Import the local .mpp; opt into only Aero Lagoona Aqua (experimental). Use a complete, authorized original copy of the exact version and architecture. Do not force another version, bypass an error, or use a security or subscription patch. If Manager does not accept this split format, stop.
Do not remove a working Spotify installation until a backup and recovery plan is in place. Installation of a differently signed app may require removing the original, which can lose local downloads and settings. Test on a spare device if possible. Verify original behavior first, then sign-in, Home, library, search and track playback within normal account limits; test again after several hours and at 24 h. If service or playback fails, stop and reinstall official Spotify. No guarantees.
 
## Credits
Public role names informed by Spicetify Android's GPL-3.0 project (https://github.com/spicetify/morphe-patches). Uses Morphe's public patcher API (https://github.com/MorpheApp/morphe-patcher). Original theme palette by SYSTECHNO. Independent; not endorsed by Spotify, Morphe or Spicetify.
Licensed GPL-3.0-only.
