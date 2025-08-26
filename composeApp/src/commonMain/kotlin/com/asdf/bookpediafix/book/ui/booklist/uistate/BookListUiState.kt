package com.asdf.bookpediafix.book.ui.booklist.uistate

import com.asdf.bookpediafix.book.util.UiText
import com.asdf.bookpediafix.services.data.model.Book

data class BookListUiState(
    val searchQuery: String = "Kotlin",
    val searchResults: List<Book> = emptyList(),
    val favoriteBooks: List<Book> = emptyList(),
    val isLoading: Boolean = true,
    val selectedTabIndex: Int = 0,
    val errorMessage: UiText? = null
)