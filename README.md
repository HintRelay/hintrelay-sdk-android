# HintRelay Android SDK

The `:hintrelay` Android library offers local feedback triggers for Jetpack Compose and Views. The `:example` app displays the selected project key. There is no network transport, persistent storage or published artifact yet.

## Build and test

Use JDK 21, Android SDK Platform 37.1 and the checked-in Gradle wrapper. Set `ANDROID_HOME` or use Android Studio's local SDK configuration.

```sh
./gradlew :hintrelay:testDebugUnitTest :hintrelay:lintDebug :hintrelay:assembleDebug :example:assembleDebug :example:lintDebug
```

Open the root project in Android Studio and run `example`. See the [integration notes](docs/README.md) for both UI options.
