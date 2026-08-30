package com.yokoro12.osmcomose.openstreetmap_compose_multiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform