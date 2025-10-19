package org.example.project.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel managing chat state and logic
 * This is shared across all platforms!
 */
class ChatViewModel : ViewModel() {

    private val chatService = ChatService()

    // Internal mutable state
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    private val _isLoading = MutableStateFlow(false)

    // Public read-only state
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    /**
     * Sends a user message and gets AI response
     * @param text User's message text
     */
    fun sendMessage(text: String) {
        if (text.isBlank()) return

        // Add user message
        val userMessage = ChatMessage(text = text, isFromUser = true)
        _messages.value = _messages.value + userMessage

        // Get AI response in background
        viewModelScope.launch {
            _isLoading.value = true

            try {
                val responseText = chatService.sendMessage(text)
                val aiMessage = ChatMessage(text = responseText, isFromUser = false)
                _messages.value = _messages.value + aiMessage
            } catch (e: Exception) {
                val errorMessage = ChatMessage(
                    text = "Sorry, something went wrong: ${e.message}",
                    isFromUser = false
                )
                _messages.value = _messages.value + errorMessage
            } finally {
                _isLoading.value = false
            }
        }
    }

    /**
     * Clears all messages
     */
    fun clearMessages() {
        _messages.value = emptyList()
    }
}