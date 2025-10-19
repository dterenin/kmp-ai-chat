package org.example.project

import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main() {
    // Load configuration from environment variables
    val apiKey = System.getenv("AI_API_KEY") ?: System.getenv("GROQ_API_KEY")
        ?: error("AI_API_KEY environment variable not set! Please set it before running the server.")

    val baseUrl = System.getenv("AI_BASE_URL") ?: "https://api.groq.com/openai/v1"
    val model = System.getenv("AI_MODEL") ?: "llama-3.3-70b-versatile"

    println("Starting Ktor server on port $SERVER_PORT")
    println("AI Configuration:")
    println("  - Base URL: $baseUrl")
    println("  - Model: $model")
    println("  - API Key: ${apiKey.take(10)}...") // Show first 10 chars for verification

    val aiConfig = AIConfig(
        apiKey = apiKey,
        baseUrl = baseUrl,
        model = model
    )

    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = {
        module(aiConfig)
    }).start(wait = true)
}

fun Application.module(aiConfig: AIConfig) {
    // Initialize AI service
    val aiService = AIService(aiConfig)

    // Install plugins
    install(ContentNegotiation) {
        json()  // Enable JSON serialization
    }

    install(CORS) {
        // Allow requests from any origin (for web clients)
        anyHost()
        allowMethod(HttpMethod.Options)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Get)
        allowHeader(HttpHeaders.ContentType)
    }

    routing {
        // Health check endpoint
        get("/") {
            call.respondText("Ktor Chat Server is running! Use POST /chat to send messages.")
        }

        // Chat endpoint
        post("/chat") {
            try {
                // Parse incoming request
                val request = call.receive<ChatRequest>()
                println("Received message: ${request.message}")

                // Call AI API
                val aiResponse = aiService.sendMessage(request.message)
                println("AI response: $aiResponse")

                // Send response back to client
                call.respond(ChatResponse(response = aiResponse))

            } catch (e: Exception) {
                println("Error processing chat: ${e.message}")
                e.printStackTrace()
                call.respond(
                    status = HttpStatusCode.InternalServerError,
                    message = ChatResponse(response = "Error: ${e.message}")
                )
            }
        }
    }
}