package com.example.bookshelfapp.model

import kotlinx.serialization.Serializable

data class Book(
    val id: String,
    val thumbnailUrl: String,
)

@Serializable
data class BookID(
    val id: String,
)

@Serializable
data class BookThumbnail(
    val thumbnail: String,
)