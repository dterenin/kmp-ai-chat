package org.example.project.chat

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/**
 * Request/Response models for our server API
 */
@Serializable
data class ChatRequest(val message: String)

@Serializable
data class ChatResponse(val response: String)

/**
 * Chat service that calls our Ktor server
 * Server handles Groq API communication
 */
class ChatService {

    private val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
            })
        }

        install(HttpTimeout) {
            requestTimeoutMillis = ChatConfig.REQUEST_TIMEOUT
            connectTimeoutMillis = ChatConfig.CONNECT_TIMEOUT
            socketTimeoutMillis = ChatConfig.SOCKET_TIMEOUT
        }
    }

    /**
     * Sends a message to our server and gets AI response
     * Automatically retries with fallback URLs if connection fails
     * @param message User's message
     * @return AI response text from AI
     */
    suspend fun sendMessage(message: String): String {
        // List of URLs to try (in order)
        val urlsToTry = buildList {
            add(ChatConfig.serverUrl)  // Primary URL (10.0.2.2 for Android, localhost for others)

            // Fallback URLs for Android (in case 10.0.2.2 doesn't work)
            if (ChatConfig.serverUrl.contains("10.0.2.2")) {
                add("http://192.168.1.66:8080")  // Your Mac's IP (update if needed)
                add("http://localhost:8080")     // Try localhost too
            }
        }

        var lastError: Exception? = null

        // Try each URL until one works
        for (url in urlsToTry) {
            try {
                val response: ChatResponse = httpClient.post("$url/chat") {
                    contentType(ContentType.Application.Json)
                    setBody(ChatRequest(message = message))
                }.body()

                return response.response
            } catch (e: Exception) {
                lastError = e
                // Continue to next URL
            }
        }

        // All URLs failed
        return """
            Error: Could not reach server

            Tried URLs:
            ${urlsToTry.joinToString("\n")}

            Make sure:
            1. Server is running (./gradlew :server:run)
            2. Server is on localhost:8080
            3. For Android: Check network permissions

            Last error: ${lastError?.message}
        """.trimIndent()
    }
}