package com.asdf.bookpediafix.services.data.source.network

import com.asdf.bookpediafix.services.base.Result
import com.asdf.bookpediafix.services.data.model.SearchResponse
import com.asdf.bookpediafix.services.data.repository.BookWork
import com.asdf.bookpediafix.services.util.DataError

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null
    ): Result<SearchResponse, DataError.Remote>

    suspend fun getBookDetails(
        bookWorkId: String
    ): Result<BookWork, DataError.Remote>

}