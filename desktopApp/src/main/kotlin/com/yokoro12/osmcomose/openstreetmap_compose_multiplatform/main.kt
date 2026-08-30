package com.yokoro12.osmcomose.openstreetmap_compose_multiplatform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "openstreetmap_compose_multiplatform",
    ) {
        App()
    }
}