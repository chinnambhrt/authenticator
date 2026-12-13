# Authenticator

[![CI](https://github.com/chinnambhrt/authenticator/actions/workflows/ci.yml/badge.svg)](https://github.com/chinnambhrt/authenticator/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](license.md)

An Android two-factor authentication app that generates time-based one-time passwords (TOTP), following [RFC 6238](https://www.rfc-editor.org/rfc/rfc6238). Accounts are added by scanning a QR code or entering the secret by hand, and codes are generated entirely on the device.

## Features

- Add accounts by scanning an `otpauth://` QR code, or by entering the secret manually
- SHA-1, SHA-256 and SHA-512, with configurable digits and time step
- Copy a code to the clipboard with one tap
- Pin accounts to the top of the list
- Dark mode
- No network access needed to generate codes; see the [privacy policy](privacy-policy.md)

## Correctness

The TOTP implementation ([`TOTP.kt`](app/src/main/java/online/chinnam/android/authenticator/totp/TOTP.kt)) is tested against all 18 reference vectors in RFC 6238, Appendix B, for SHA-1, SHA-256 and SHA-512 ([`TOTPTest.kt`](app/src/test/java/online/chinnam/android/authenticator/totp/TOTPTest.kt)). CI runs the unit tests and a debug build on every push and pull request.

## How it works

```mermaid
flowchart LR
    QR[QR code scanner<br/>Play services] -->|otpauth URI| E[TotpEntity]
    M[Manual entry] --> C[AddTotpController]
    C --> E
    E --> DB[(Room database)]
    DB --> R[TotpRepository]
    R --> G[TotpGenerator<br/>timer per account]
    G --> T[TOTP<br/>HMAC + dynamic truncation]
    G -->|StateFlow| UI[Jetpack Compose UI]
```

- **UI:** Jetpack Compose, with a controller per screen exposing state through Kotlin `StateFlow`
- **Dependency injection:** Hilt
- **Storage:** Room
- **Concurrency:** Kotlin coroutines
- **QR scanning:** Google Play services code scanner

## Build

Requires JDK 17 and the Android SDK (compile SDK 35, minimum SDK 30, Android 11).

```sh
./gradlew testDebugUnitTest   # unit tests
./gradlew assembleDebug       # debug APK in app/build/outputs/apk/debug/
```

## Contributing

See [contributing.md](contributing.md) and the [code of conduct](CODE_OF_CONDUCT.md).

## License

[MIT](license.md)
