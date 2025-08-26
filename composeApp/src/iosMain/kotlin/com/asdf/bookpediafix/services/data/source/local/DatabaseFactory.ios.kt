package com.asdf.bookpediafix.services.data.source.local

import androidx.room.Room
import androidx.room.RoomDatabase

// iosMain
actual class DatabaseFactory {
    actual fun create(): FavoriteBookDatabase {
        val driver = NativeSqliteDriver(
            schema = FavoriteBookDatabase.Schema,
            name = FavoriteBookDatabase.DB_NAME
        )
        return FavoriteBookDatabase(driver)
    }
}
