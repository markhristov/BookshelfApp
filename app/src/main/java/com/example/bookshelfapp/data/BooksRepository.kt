package com.example.bookshelfapp.data

import android.R.attr.thumbnail
import com.example.bookshelfapp.model.Book
import com.example.bookshelfapp.network.BooksApiService

interface BooksRepository {
    suspend fun getBooks(query: String): List<Book>
}

class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {
    override suspend fun getBooks(query: String): List<Book> {
        val bookIds =  booksApiService.getBookIDs(query).items
        return bookIds.map { id ->
            val volume = booksApiService.getBookThumbnails(id.id)
            Book(id.id, volume.volumeInfo.imageLinks.thumbnail)
        }
    }
}
