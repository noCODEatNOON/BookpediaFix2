package com.asdf.bookpediafix.book.ui.bookdetail.uistate

import com.asdf.bookpediafix.services.data.model.Book

data class BookDetailUiState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val book: Book? = null,
)
