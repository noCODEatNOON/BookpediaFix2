package com.asdf.bookpediafix.book.ui.bookdetail.model

import com.asdf.bookpediafix.services.data.model.Book

sealed interface BookDetailCallback {
    data object OnBackClick : BookDetailCallback
    data object OnFavoriteClick : BookDetailCallback
    data class OnSelectedBookChange(val book: Book): BookDetailCallback
}