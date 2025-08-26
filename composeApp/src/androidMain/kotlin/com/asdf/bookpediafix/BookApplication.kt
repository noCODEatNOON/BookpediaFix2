package com.asdf.bookpediafix

import android.app.Application
import com.asdf.bookpediafix.services.di.initKoin
import org.koin.android.ext.koin.androidContext

class BookApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@BookApplication)
        }
    }
}