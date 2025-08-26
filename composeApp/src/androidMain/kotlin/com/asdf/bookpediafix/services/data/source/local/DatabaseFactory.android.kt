package com.asdf.bookpediafix.services.data.source.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

// androidMain
actual class DatabaseFactory(
    private val context: Context
) {
    actual fun create(): FavoriteBookDatabase {
        val appContext = context.applicationContext
        val dbFile = appContext.getDatabasePath(FavoriteBookDatabase.DB_NAME)

        return Room.databaseBuilder(
            context = appContext,
            klass = FavoriteBookDatabase::class.java,
            name = dbFile.absolutePath
        ).build()
    }
}
