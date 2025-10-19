package org.example.project

class WasmPlatform: Platform {
    override val name: String = "Web with Kotlin/Wasm"
    override val serverUrl: String = "http://localhost:8080"  // Web browser uses localhost
}

actual fun getPlatform(): Platform = WasmPlatform()