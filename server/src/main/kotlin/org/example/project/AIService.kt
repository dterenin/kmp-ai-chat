package org.example.project

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.okhttp.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

/**
 * Configuration for OpenAI-compatible AI service
 */
data class AIConfig(
    val apiKey: String,
    val baseUrl: String = "https://api.groq.com/openai/v1",
    val model: String = "llama-3.3-70b-versatile",
    val systemPrompt: String = "You are a helpful AI assistant. Be concise and friendly."
)

/**
 * Service to interact with any OpenAI-compatible API
 * Works with: OpenAI, Groq, Anthropic, Ollama, LM Studio, etc.
 *
 * Example configurations:
 * - Groq: baseUrl = "https://api.groq.com/openai/v1"
 * - OpenAI: baseUrl = "https://api.openai.com/v1"
 * - Ollama: baseUrl = "http://localhost:11434/v1"
 * - LM Studio: baseUrl = "http://localhost:1234/v1"
 */
class AIService(private val config: AIConfig) {

    private val httpClient = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true  // Ignore fields we don't need
                prettyPrint = true
            })
        }
        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.INFO
        }
    }

    /**
     * Sends a message to the AI and gets response
     * @param userMessage The user's message
     * @return AI's response text
     */
    suspend fun sendMessage(userMessage: String): String {
        // Build request with conversation history
        val request = OpenAIChatRequest(
            model = config.model,
            messages = listOf(
                OpenAIMessage(
                    role = "system",
                    content = config.systemPrompt
                ),
                OpenAIMessage(
                    role = "user",
                    content = userMessage
                )
            ),
            temperature = 0.7,
            max_tokens = 1024
        )

        // Make HTTP POST request to API
        val response: OpenAIChatResponse = httpClient.post("${config.baseUrl}/chat/completions") {
            headers {
                append(HttpHeaders.Authorization, "Bearer ${config.apiKey}")
                append(HttpHeaders.ContentType, ContentType.Application.Json.toString())
            }
            setBody(request)
        }.body()

        // Extract AI's message from response
        return response.choices.firstOrNull()?.message?.content
            ?: "Sorry, I couldn't generate a response."
    }

    /**
     * Clean up resources
     */
    fun close() {
        httpClient.close()
    }
}