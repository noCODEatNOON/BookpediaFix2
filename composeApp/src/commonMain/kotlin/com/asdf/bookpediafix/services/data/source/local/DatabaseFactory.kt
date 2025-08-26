package com.asdf.bookpediafix.services.data.source.local

import androidx.room.RoomDatabase

expect class DatabaseFactory {
    fun create(): FavoriteBookDatabase
}