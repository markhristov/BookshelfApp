package com.example.bookshelfapp.network

import com.example.bookshelfapp.model.BooksResponse
import com.example.bookshelfapp.model.VolumeResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BooksApiService {
    @GET("volumes")
    suspend fun getBookIDs(
        @Query("q") query: String,
    ): BooksResponse

    @GET("volumes/{id}")
    suspend fun getBookThumbnails(
        @Path("id") id: String,
    ): VolumeResponse
}
