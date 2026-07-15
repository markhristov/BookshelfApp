package com.example.bookshelfapp

import com.example.bookshelfapp.fake.FakeDataSource
import com.example.bookshelfapp.fake.FakeNetworkBooksRepository
import com.example.bookshelfapp.rules.TestDispatcherRule
import com.example.bookshelfapp.ui.screens.BooksUiState
import com.example.bookshelfapp.ui.screens.BooksViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class BooksViewModelTest {

    @get:Rule
    val testDispatcher = TestDispatcherRule()

    @Test
    fun booksViewModel_getBooksPhotos_verifyBooksUiStateSuccess() =
        runTest {
            val booksViewModel = BooksViewModel(
                booksRepository = FakeNetworkBooksRepository()
            )
            assertEquals(
                BooksUiState.Success(FakeDataSource.books),
                booksViewModel.booksUiState
            )
        }
}
