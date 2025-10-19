package org.example.project.chat

import org.example.project.getPlatform

/**
 * Chat configuration
 * Centralized place for all chat-related settings
 */
object ChatConfig {
    /**
     * Server base URL - automatically uses correct address per platform:
     * - Android emulator: 10.0.2.2 (special address to reach host machine)
     * - Desktop/Web: localhost (direct connection)
     */
    val serverUrl: String
        get() = getPlatform().serverUrl

    /**
     * Request timeout in milliseconds
     */
    const val REQUEST_TIMEOUT = 60_000L

    /**
     * Connection timeout in milliseconds
     */
    const val CONNECT_TIMEOUT = 10_000L

    /**
     * Socket timeout in milliseconds
     */
    const val SOCKET_TIMEOUT = 60_000L
}