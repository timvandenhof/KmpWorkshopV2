package org.workshop

class WasmPlatform: Platform {
    override val name: String = "Web with JS"
}

actual fun getPlatform(): Platform = WasmPlatform()
