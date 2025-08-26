package com.asdf.bookpediafix

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "BookpediaFix2",
        ) {
            App()
        }
    }
}