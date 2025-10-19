plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.composeHotReload) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
}

// Custom tasks for building all platforms
tasks.register("buildAll") {
    group = "build"
    description = "Build all platforms (Android, Desktop, Server)"

    dependsOn(
        ":composeApp:assembleDebug",
        ":composeApp:packageDistributionForCurrentOS",
        ":server:build"
    )

    doLast {
        println("✅ All platforms built successfully!")
        println("📱 Android APK: composeApp/build/outputs/apk/debug/composeApp-debug.apk")
        println("🖥️  Desktop: composeApp/build/compose/binaries/main/app/")
    }
}

tasks.register("runDesktop") {
    group = "application"
    description = "Run Desktop application"
    dependsOn(":composeApp:run")
}

tasks.register("runServer") {
    group = "application"
    description = "Run Ktor server (requires GROQ_API_KEY)"
    dependsOn(":server:run")
}

tasks.register("installAndroidApp") {
    group = "application"
    description = "Install Android app on connected device/emulator"
    dependsOn(":composeApp:installDebug")
}