# Masum Talking Clock — Android (Kotlin)

মাসুম বাংলা ঘড়ি বলে। প্রতি ১৫ মিনিটে বাংলায় সময় বলে।

## Open in Android Studio

1. Android Studio খুলুন।
2. **Open** চাপুন এবং এই ফোল্ডারটি নির্বাচন করুন।
3. Gradle sync শেষ হওয়া পর্যন্ত অপেক্ষা করুন।
4. **Build > Build Bundle(s) / APK(s) > Build APK(s)** চাপুন।
5. APK পাবেন `app/build/outputs/apk/debug/` ফোল্ডারে।

## Notes

- `minSdk` 26, `targetSdk` 35
- বাংলা TTS না থাকলে ডিভাইসের ডিফল্ট ভাষায় বলার চেষ্টা করবে
- বাংলা ভয়েস পেতে ফোনের Settings > Text-to-Speech-এ Bengali voice ইনস্টল করুন
