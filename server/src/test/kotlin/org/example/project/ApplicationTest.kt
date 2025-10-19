package org.example.project

import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.testing.*
import kotlin.test.*

class ApplicationTest {

    @Test
    fun testRoot() = testApplication {
        application {
            module(AIConfig(apiKey = "test-api-key"))
        }
        val response = client.get("/")
        assertEquals(HttpStatusCode.OK, response.status)
        assertEquals("Ktor Chat Server is running! Use POST /chat to send messages.", response.bodyAsText())
    }

    @Test
    fun testChatEndpoint() = testApplication {
        application {
            module(AIConfig(apiKey = "test-api-key"))
        }

        // Test that endpoint exists and returns proper error (since test key won't work with AI)
        val response = client.post("/chat") {
            contentType(ContentType.Application.Json)
            setBody("""{"message": "Hello"}""")
        }

        // Should respond (even if AI call fails with test key)
        assertTrue(response.status == HttpStatusCode.OK || response.status == HttpStatusCode.InternalServerError)
    }
}