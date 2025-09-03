# AI Keyboard (Full)
This project is a feature-ready Android IME keyboard with:
- Custom InputMethodService (keyboard)
- Local Room DB for preferences/themes
- Optional Firebase Firestore sync (consent-based)
- AdMob integration (App ID set; banners in Settings, interstitial/rewarded hooks)

**Important:** Keyboard apps must never capture sensitive user input. This sample app explicitly avoids sending typed text to network. Only non-sensitive preferences may be synced when user opts-in.

## Setup
1. Replace `app/google-services.json` with your Firebase config if using Firestore.
2. Open project in Android Studio.
3. Replace placeholder ad unit IDs in `activity_settings.xml` or `AdsManager` with your real ad unit IDs.
4. Build → Build APK(s). APK location: `app/build/outputs/apk/debug/app-debug.apk`

## AdMob App ID embedded:
ca-app-pub-3671846886229938~2610819371
