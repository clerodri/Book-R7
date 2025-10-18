package org.clerodri.bookr7

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Book R7",
    ) {
        App()
    }
}