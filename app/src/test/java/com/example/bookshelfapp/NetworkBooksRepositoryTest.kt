package com.example.bookshelfapp

import com.example.bookshelfapp.data.NetworkBooksRepository
import com.example.bookshelfapp.fake.FakeBooksApiService
import com.example.bookshelfapp.fake.FakeDataSource
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class NetworkBooksRepositoryTest {

    @Test
    fun networkBooksPhotosRepository_getBooksPhotos_verifyPhotoList() =
        runTest {
            val repository = NetworkBooksRepository(
                booksApiService = FakeBooksApiService()
            )
            assertEquals(FakeDataSource.books,
                repository.getBooks("fantasy"))
        }
}
