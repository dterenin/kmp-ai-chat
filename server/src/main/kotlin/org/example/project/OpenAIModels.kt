package org.example.project

import kotlinx.serialization.Serializable

/**
 * Request model for OpenAI-compatible Chat Completions API
 * Works with: OpenAI, Groq, Anthropic, Ollama, LM Studio, etc.
 */
@Serializable
data class OpenAIChatRequest(
    val model: String,
    val messages: List<OpenAIMessage>,
    val temperature: Double = 1.0,
    val max_tokens: Int = 1024
)

/**
 * Single message in the conversation
 */
@Serializable
data class OpenAIMessage(
    val role: String,  // "system", "user", or "assistant"
    val content: String
)

/**
 * Response from OpenAI-compatible API
 */
@Serializable
data class OpenAIChatResponse(
    val id: String,
    val model: String,
    val choices: List<OpenAIChoice>,
    val usage: OpenAIUsage? = null
)

/**
 * A choice in the response (usually just one)
 */
@Serializable
data class OpenAIChoice(
    val index: Int,
    val message: OpenAIMessage,
    val finish_reason: String? = null
)

/**
 * Token usage statistics
 */
@Serializable
data class OpenAIUsage(
    val prompt_tokens: Int,
    val completion_tokens: Int,
    val total_tokens: Int
)

/**
 * Simple request/response models for our API endpoint
 */
@Serializable
data class ChatRequest(
    val message: String
)

@Serializable
data class ChatResponse(
    val response: String
)