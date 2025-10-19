# Build Guide

## Quick Commands

```bash
# Build all platforms
./build-all.sh build

# Run on specific platform
./build-all.sh run-android
./build-all.sh run-desktop
./build-all.sh run-web
./build-all.sh run-server
```

## Individual Platforms

### Android
```bash
./gradlew :composeApp:installDebug
adb shell am start -n org.example.project/.MainActivity
```

### Desktop
```bash
./gradlew :composeApp:run
```

### Web
```bash
./gradlew kotlinWasmUpgradeYarnLock
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```

### iOS
```bash
open iosApp/iosApp.xcodeproj
# In Xcode: Select "iosApp" scheme, choose iPhone simulator, click Run
```

### Server
```bash
export AI_API_KEY="your-key"
./gradlew :server:run
```

## Gradle Tasks

```bash
./gradlew buildAll          # Build everything
./gradlew runDesktop        # Run desktop app
./gradlew runServer         # Run server
./gradlew installAndroidApp # Install Android
```

## Testing

```bash
curl http://localhost:8080  # Test server
./gradlew test              # Run all tests
```