package org.example.project

class JsPlatform: Platform {
    override val name: String = "Web with Kotlin/JS"
    override val serverUrl: String = "http://localhost:8080"  // Web browser uses localhost
}

actual fun getPlatform(): Platform = JsPlatform()