# Authenticator

A small, offline Android app for two-factor authentication. It generates time-based one-time passwords (TOTP, [RFC 6238](https://datatracker.ietf.org/doc/html/rfc6238)) for your accounts and keeps every secret on the device: no network access, no analytics, no account.

![Kotlin](https://img.shields.io/badge/Kotlin-2.1-7F52FF)
![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4)
![Min SDK](https://img.shields.io/badge/minSdk-30-3DDC84)
![License](https://img.shields.io/badge/license-MIT-blue)

## Features

- Add accounts by entering the setup key from any 2FA-enabled service
- Live 6-digit codes with a countdown for each 30-second window
- HMAC-SHA1, SHA-256 and SHA-512 supported in the TOTP generator
- Tap to copy a code to the clipboard
- Pin frequently used accounts to the top
- Light and dark themes

## Architecture

The app follows a layered structure with dependency injection throughout:

```text
ui/screens, ui/components   Jetpack Compose UI
        │
controllers                 Screen state and user actions
        │
repository                  TotpRepository, SettingsRepository
        │
data (Room)                 AuthenticatorDatabase, DAOs, entities
        │
totp                        TOTP generation (RFC 6238 / RFC 4226) and timer
```

| Concern | Library |
|---|---|
| UI | [Jetpack Compose](https://developer.android.com/jetpack/compose) |
| Dependency injection | [Hilt](https://developer.android.com/training/dependency-injection/hilt-android) |
| Persistence | [Room](https://developer.android.com/topic/libraries/architecture/room) |
| Concurrency | [Kotlin Coroutines](https://developer.android.com/kotlin/coroutines) |
| Serialization | [Kotlin Serialization](https://kotlinlang.org/docs/serialization.html) |

The TOTP implementation in `totp/` is written from the RFCs with the JDK's `javax.crypto.Mac`; it does not depend on a third-party OTP library.

## Build and run

Requirements: Android Studio (Ladybug or later), JDK 17, an emulator or device on Android 11 (API 30) or later.

```sh
git clone https://github.com/chinnambhrt/authenticator.git
cd authenticator
./gradlew assembleDebug        # build
./gradlew installDebug         # install on a connected device
```

## Privacy

The app collects no personal data. See the [privacy policy](privacy-policy.md).

## Contributing

See [contributing.md](contributing.md) and the [code of conduct](CODE_OF_CONDUCT.md).

## License

[MIT](LICENSE)
