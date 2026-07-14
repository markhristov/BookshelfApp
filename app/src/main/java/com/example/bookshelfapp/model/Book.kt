package com.example.bookshelfapp.model

import kotlinx.serialization.Serializable

@Serializable
data class BooksResponse(
    val items: List<BookID>
)
data class Book(
    val id: String,
    val thumbnailUrl: String,
)

@Serializable
data class BookID(
    val id: String,
)

@Serializable
data class VolumeResponse(
    val volumeInfo: VolumeInfo
)


@Serializable
data class VolumeInfo(
    val imageLinks: ImageLinks
)
@Serializable
data class ImageLinks(
    val thumbnail: String
)
