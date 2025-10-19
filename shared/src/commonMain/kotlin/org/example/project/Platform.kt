package org.example.project

interface Platform {
    val name: String
    val serverUrl: String  // Platform-specific server URL
}

expect fun getPlatform(): Platform