# Masum Talking Clock — Handbuilt APK

A 4,290-byte Android APK built by writing the DEX, binary AndroidManifest.xml, ZIP container and v1 signature directly with Python. No Gradle, Android Studio or Python runtime is included in the APK.

## Download and decode

1. Download `MasumTalkingClock.apk.b64`.
2. Run:

```bash
python decode_apk.py
```

3. Install the generated `MasumTalkingClock.apk` on Android 8.0+ (API 26+).

## Details

- APK size: 4,290 bytes
- SHA-256: `d23bf3ff71413172b2652813d762e89eac5c84bfc97952e9664b0ea2172ce72f`
- Native `TextClock` and Android `TextToSpeech`
- No WebView, Python runtime or third-party libraries
- Self-signed v1 certificate

## Warning

The APK has not been install-tested on a physical device. It is self-signed and is not published on Google Play. Enable installation from unknown sources before installing.
