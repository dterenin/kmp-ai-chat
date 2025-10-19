# KMP Chat App

Full-stack Kotlin Multiplatform chat with OpenAI-compatible AI.

## Quick Start

**1. Start server:**
```bash
export AI_API_KEY="gsk_your_groq_key"  # Get from console.groq.com
./gradlew :server:run
```

**2. Run app:**
```bash
./build-all.sh run-desktop  # or: run-android, run-web
```

Or open `iosApp/iosApp.xcodeproj` in Xcode for iOS.

## Features

- ✅ 90% shared code across Android, iOS, Desktop, Web
- ✅ Ktor backend with any OpenAI-compatible API (Groq, OpenAI, Claude, Ollama)
- ✅ Same Compose UI on all platforms
- ✅ True native apps (not wrappers)

## Architecture

```
Client Apps (Kotlin) → Ktor Server (Kotlin) → AI API
```

**Shared:**
- `shared/` - Business logic, models
- `composeApp/` - Compose UI (works on all platforms)

**Platform-specific:**
- `composeApp/src/androidMain/` - Android entry point
- `composeApp/src/jvmMain/` - Desktop entry point
- `iosApp/` - iOS SwiftUI wrapper
- `server/` - Ktor backend

## Documentation

- [BUILD_GUIDE.md](BUILD_GUIDE.md) - Build & run commands
- [AI_PROVIDERS.md](AI_PROVIDERS.md) - Configure AI providers

## Platform Commands

### Android
```bash
./gradlew :composeApp:installDebug
```

### Desktop
```bash
./gradlew :composeApp:run
```

### Web
```bash
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```

### iOS
```bash
open iosApp/iosApp.xcodeproj
```

### Server
```bash
export AI_API_KEY="your-key"
./gradlew :server:run
```

## Stack

- Kotlin Multiplatform
- Compose Multiplatform
- Ktor (client + server)
- OpenAI-compatible APIs

## Learn More

- [Kotlin Multiplatform](https://www.jetbrains.com/kotlin-multiplatform/)
- [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform)
- [Ktor](https://ktor.io/)
