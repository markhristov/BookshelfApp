package com.example.bookshelfapp.data

import com.example.bookshelfapp.model.Book
import com.example.bookshelfapp.network.BooksApiService

interface BooksRepository {
    suspend fun getBooks(): List<Book>
}

  class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {
    override suspend fun getBooks(): List<Book> = booksApiService.getBooks()


}
