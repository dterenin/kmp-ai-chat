#!/bin/bash

# Build script for all KMP platforms
# Usage: ./build-all.sh [build|run|clean]

set -e  # Exit on error

ACTION=${1:-build}  # Default to 'build' if no argument

echo "=================================="
echo "KMP Multi-Platform Build Script"
echo "=================================="
echo "Action: $ACTION"
echo ""

case $ACTION in
  clean)
    echo "🧹 Cleaning all builds..."
    ./gradlew clean
    ;;

  build)
    echo "📦 Building all platforms..."
    echo ""

    echo "1️⃣ Building Android..."
    ./gradlew :composeApp:assembleDebug

    echo ""
    echo "2️⃣ Building Desktop (JVM)..."
    ./gradlew :composeApp:packageDistributionForCurrentOS

    echo ""
    echo "3️⃣ Building Server..."
    ./gradlew :server:build

    echo ""
    echo "✅ All platforms built successfully!"
    echo ""
    echo "📱 Android APK: composeApp/build/outputs/apk/debug/composeApp-debug.apk"
    echo "🖥️  Desktop: composeApp/build/compose/binaries/main/app/"
    echo "🌐 Web: Run './build-all.sh run-web' to start dev server"
    ;;

  install-android)
    echo "📱 Installing Android app..."
    ./gradlew :composeApp:installDebug
    echo "✅ Android app installed on device/emulator"
    ;;

  run-android)
    echo "📱 Installing and launching Android app..."
    ./gradlew :composeApp:installDebug
    adb shell am start -n org.example.project/.MainActivity 2>/dev/null || \
      /Users/machine/Library/Android/sdk/platform-tools/adb shell am start -n org.example.project/.MainActivity
    echo "✅ Android app launched"
    ;;

  run-desktop)
    echo "🖥️  Running Desktop app..."
    ./gradlew :composeApp:run
    ;;

  run-web)
    echo "🌐 Starting Web dev server..."
    echo "First, fixing Wasm yarn lock..."
    ./gradlew kotlinWasmUpgradeYarnLock
    echo ""
    echo "Starting Wasm development server..."
    ./gradlew :composeApp:wasmJsBrowserDevelopmentRun
    ;;

  run-server)
    echo "🚀 Starting Ktor server..."
    if [ -z "$AI_API_KEY" ] && [ -z "$GROQ_API_KEY" ]; then
      echo "⚠️  Warning: AI_API_KEY not set!"
      echo "Please export it first:"
      echo ""
      echo "For Groq (default):"
      echo "  export AI_API_KEY='your-groq-key'"
      echo ""
      echo "For OpenAI:"
      echo "  export AI_API_KEY='your-openai-key'"
      echo "  export AI_BASE_URL='https://api.openai.com/v1'"
      echo "  export AI_MODEL='gpt-4'"
      echo ""
      echo "For Ollama (local):"
      echo "  export AI_API_KEY='ollama'"
      echo "  export AI_BASE_URL='http://localhost:11434/v1'"
      echo "  export AI_MODEL='llama2'"
      exit 1
    fi
    ./gradlew :server:run
    ;;

  test-all)
    echo "🧪 Running all tests..."
    ./gradlew test
    ;;

  *)
    echo "Usage: ./build-all.sh [command]"
    echo ""
    echo "Commands:"
    echo "  clean              - Clean all builds"
    echo "  build              - Build all platforms (default)"
    echo "  install-android    - Install Android app"
    echo "  run-android        - Install and launch Android app"
    echo "  run-desktop        - Run Desktop app"
    echo "  run-web            - Run Web app (Wasm)"
    echo "  run-server         - Start Ktor server"
    echo "  test-all           - Run all tests"
    echo ""
    echo "Examples:"
    echo "  ./build-all.sh build"
    echo "  ./build-all.sh run-desktop"
    echo "  ./build-all.sh run-server"
    exit 1
    ;;
esac

echo ""
echo "Done! ✨"