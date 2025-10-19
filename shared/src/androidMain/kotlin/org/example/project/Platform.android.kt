package org.example.project

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"

    // Android emulator special addresses:
    // 10.0.2.2 - Host machine's localhost (emulator)
    // For physical devices, you'll need your Mac's IP address on the same WiFi
    override val serverUrl: String = System.getProperty("server.url")
        ?: "http://10.0.2.2:8080"
}

actual fun getPlatform(): Platform = AndroidPlatform()