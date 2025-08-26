package com.asdf.bookpediafix.book.ui.booklist.model

import com.asdf.bookpediafix.services.data.model.Book

sealed interface BookListAction {
    data class OnSearchQueryChange(val query: String): BookListAction
    data class OnBookClick(val book: Book): BookListAction
    data class OnTabSelected(val index: Int): BookListAction
}