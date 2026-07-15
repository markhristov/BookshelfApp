package com.example.bookshelfapp.fake

import com.example.bookshelfapp.data.BooksRepository
import com.example.bookshelfapp.model.Book

class FakeNetworkBooksRepository : BooksRepository {
    override suspend fun getBooks(query: String): List<Book> {
        return FakeDataSource.books
    }
}