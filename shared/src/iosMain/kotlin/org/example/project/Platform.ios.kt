package org.example.project

import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
    override val serverUrl: String = "http://localhost:8080"  // iOS simulator uses localhost
}

actual fun getPlatform(): Platform = IOSPlatform()