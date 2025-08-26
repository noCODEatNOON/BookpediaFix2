package com.asdf.bookpediafix

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.asdf.bookpediafix.services.di.initKoin
import io.ktor.client.engine.darwin.Darwin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App(
        engine = remember { Darwin.create() }
    )
}