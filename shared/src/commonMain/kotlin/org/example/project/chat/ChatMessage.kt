package org.example.project.chat

/**
 * Represents a single chat message
 * @param text The message content
 * @param isFromUser true if message is from user, false if from AI
 */
data class ChatMessage(
    val text: String,
    val isFromUser: Boolean
)