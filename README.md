# TokenLens Android

A local-first Android application for understanding AI API token usage. OpenAI is the first provider. The project is built with Kotlin and Jetpack Compose.

## Current milestone: UI foundation (v0.1.0)

Included:
- Native Android / Jetpack Compose project
- TokenLens dark and light Material 3 color schemes (system theme by default)
- Bottom navigation: Dashboard, Analytics, Counter, Settings
- Initial versions of all six Stitch design areas (Budget and OpenAI connection are scheduled for the next UI pass)
- Clearly labeled demo figures
- Basic offline text-size estimate (not an exact model tokenizer)

Not yet implemented:
- OpenAI API connection
- Organization Admin API usage/cost reporting
- Exact model tokenizers
- Encrypted API-key storage
- Persistent usage history, budgets, alerts, export
- Light/dark/system preference persistence

## Build

Open this folder in Android Studio and let Gradle sync. Use JDK 17 and Android SDK 35.

To build a debug APK:
```bash
./gradlew assembleDebug
```
The APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

This starter ZIP does not include the Gradle wrapper JAR. Generate the wrapper once from a machine with Gradle installed:
```bash
gradle wrapper --gradle-version 8.9
```

## GitHub Actions

A workflow will be added after the first local/CI build is validated. Do not treat the demo numbers as actual OpenAI account usage.

## Security direction

API keys must never be committed to Git. The planned implementation stores user-provided credentials using Android Keystore-backed encryption. Organization-wide usage reporting requires the appropriate OpenAI organization Admin API credentials and permissions. A standard project API key only supports usage tracking for requests made through that integration, not arbitrary ChatGPT subscription usage.
