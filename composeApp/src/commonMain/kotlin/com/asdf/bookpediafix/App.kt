package com.asdf.bookpediafix

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.asdf.bookpediafix.book.navigation.NavigationHost
import com.asdf.bookpediafix.services.di.platformModule
import com.asdf.bookpediafix.services.di.sharedModule
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication
import org.koin.core.KoinApplication

@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(
            listOf(
                sharedModule,
                platformModule
            )
        )
    }) {
        MaterialTheme {
            NavigationHost()
        }
    }
}