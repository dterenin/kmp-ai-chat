package org.example.project.chat

import kotlinx.coroutines.delay

/**
 * Simple chat service with mock AI responses
 * In a real app, this would call an AI API like OpenAI
 */
class ChatService {

    private val responses = listOf(
        "That's interesting! Tell me more.",
        "I understand what you mean.",
        "How does that make you feel?",
        "That's a great question!",
        "I'm here to help you with that.",
        "Let me think about that...",
    )

    /**
     * Sends a message and gets AI response
     * @param message User's message
     * @return AI response text
     */
    suspend fun sendMessage(message: String): String {
        // Simulate network delay
        delay(1000)

        // Simple mock response based on user input
        return when {
            message.contains("hello", ignoreCase = true) -> "Hello! How can I help you today?"
            message.contains("how are you", ignoreCase = true) -> "I'm doing great! Thanks for asking."
            message.contains("bye", ignoreCase = true) -> "Goodbye! Have a wonderful day!"
            else -> responses.random()
        }
    }
}