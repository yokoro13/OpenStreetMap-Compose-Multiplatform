package com.yokoro12.osmcomose.openstreetmap_compose_multiplatform

class JVMPlatform : Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()