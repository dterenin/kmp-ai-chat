package org.example.project

class JVMPlatform: Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
    override val serverUrl: String = "http://localhost:8080"  // Desktop uses localhost
}

actual fun getPlatform(): Platform = JVMPlatform()