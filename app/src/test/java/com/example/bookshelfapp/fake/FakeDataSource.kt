package com.example.bookshelfapp.fake

import com.example.bookshelfapp.model.Book
import com.example.bookshelfapp.model.BookID


object FakeDataSource {
    private const val idOne = "img1"
    private const val idTwo = "img2"

    private const val thumbnailOne = "url.one"
    private const val thumbnailTwo = "url.two"
    val bookIDs = listOf(
        BookID(
            id = idOne,
        ),
        BookID(
            id = idTwo,
        )
    )

    fun getThumbnails(id: String): String {
        return if (id == idOne) {
            thumbnailOne
        } else {
            thumbnailTwo
        }
    }

    val books = listOf(
        Book(
            id = idOne,
            thumbnailUrl = thumbnailOne
        ),
        Book(
            id = idTwo,
            thumbnailUrl = thumbnailTwo
        )
    )
}
