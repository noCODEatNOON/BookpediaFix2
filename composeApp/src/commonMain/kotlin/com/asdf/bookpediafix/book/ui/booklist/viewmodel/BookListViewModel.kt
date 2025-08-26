package com.asdf.bookpediafix.book.ui.booklist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.asdf.bookpediafix.book.ui.booklist.model.BookListAction
import com.asdf.bookpediafix.book.ui.booklist.uistate.BookListUiState
import com.asdf.bookpediafix.book.util.toUiText
import com.asdf.bookpediafix.services.base.onError
import com.asdf.bookpediafix.services.base.onSuccess
import com.asdf.bookpediafix.services.data.model.Book
import com.asdf.bookpediafix.services.domain.GetFavoriteBooksUseCase
import com.asdf.bookpediafix.services.domain.SearchBooksUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookListViewModel(
    private val getFavoriteBooksUseCase: GetFavoriteBooksUseCase,
    private val searchBooksUseCase: SearchBooksUseCase
) : ViewModel() {

    private var cacheBooks = emptyList<Book>()
    private var searchJob: Job? = null
    private var observeFavoriteBooksJob: Job? = null

    private val _state = MutableStateFlow(BookListUiState())
    val state: StateFlow<BookListUiState> = _state
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    init {
        observeSearchQuery()
        observeFavoriteBooks()
    }

    fun onAction(action: BookListAction) {
        when (action) {
            is BookListAction.OnSearchQueryChange -> {
                _state.update { it.copy(searchQuery = action.query) }
            }
            is BookListAction.OnBookClick -> {

            }
            is BookListAction.OnTabSelected -> {
                _state.update { it.copy(selectedTabIndex = action.index) }
            }
        }
    }

    private fun observeFavoriteBooks() {
        observeFavoriteBooksJob?.cancel()
        observeFavoriteBooksJob = getFavoriteBooksUseCase()
            .onEach { favoriteBooks ->
                _state.update { it.copy(favoriteBooks = favoriteBooks) }
            }
            .launchIn(viewModelScope)
    }

    private fun observeSearchQuery() {
        state
            .map { it.searchQuery }
            .distinctUntilChanged()
            .debounce(500L)
            .onEach { query ->
                when {
                    query.isBlank() -> {
                        _state.update {
                            it.copy(
                                errorMessage = null,
                                searchResults = cacheBooks
                            )
                        }
                    }
                    query.length > 2 -> {
                        searchJob?.cancel()
                        searchJob = searchBooks(query)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    private fun searchBooks(query: String) = viewModelScope.launch {
        _state.update { it.copy(isLoading = true) }

        searchBooksUseCase(query)
            .onSuccess { searchResults ->
                cacheBooks = searchResults
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = null,
                        searchResults = searchResults
                    )
                }
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = error.toUiText()
                    )
                }
            }
    }
}
