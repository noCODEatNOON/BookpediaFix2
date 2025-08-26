package com.asdf.bookpediafix.services.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.asdf.bookpediafix.book.ui.SelectedBookViewModel
import com.asdf.bookpediafix.book.ui.booklist.viewmodel.BookListViewModel
import com.asdf.bookpediafix.book.ui.bookdetail.viewmodel.BookDetailViewModel
import com.asdf.bookpediafix.services.data.repository.BookRepository
import com.asdf.bookpediafix.services.data.repository.BookRepositoryImpl
import com.asdf.bookpediafix.services.data.source.local.DatabaseFactory
import com.asdf.bookpediafix.services.data.source.local.FavoriteBookDatabase
import com.asdf.bookpediafix.services.data.source.network.HttpClientFactory
import com.asdf.bookpediafix.services.data.source.network.KtorRemoteBookDataSource
import com.asdf.bookpediafix.services.data.source.network.RemoteBookDataSource
import com.asdf.bookpediafix.services.domain.DeleteFromFavoritesUseCase
import com.asdf.bookpediafix.services.domain.GetBookDescriptionUseCase
import com.asdf.bookpediafix.services.domain.GetFavoriteBooksUseCase
import com.asdf.bookpediafix.services.domain.IsBookFavoriteUseCase
import com.asdf.bookpediafix.services.domain.MarkAsFavoriteUseCase
import com.asdf.bookpediafix.services.domain.SearchBooksUseCase
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    // Data
    single { HttpClientFactory.create(get()) }
    singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()
    singleOf(::BookRepositoryImpl).bind<BookRepository>()

    // Database
    single { get<DatabaseFactory>().create() }
    single { get<FavoriteBookDatabase>().favoriteBookDao }

    // UseCases
    single { SearchBooksUseCase(get()) }
    single { GetBookDescriptionUseCase(get()) }
    single { GetFavoriteBooksUseCase(get()) }
    single { IsBookFavoriteUseCase(get()) }
    single { MarkAsFavoriteUseCase(get()) }
    single { DeleteFromFavoritesUseCase(get()) }

    // ViewModels
    viewModelOf(::BookListViewModel)
    viewModelOf(::BookDetailViewModel)
    viewModelOf(::SelectedBookViewModel)
}
