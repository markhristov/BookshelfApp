package com.example.bookshelfapp.data

import android.util.Log
import com.example.bookshelfapp.model.Book
import com.example.bookshelfapp.network.BooksApiService
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

interface BooksRepository {
    suspend fun getBooks(query: String): List<Book>
}

class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {
    override suspend fun getBooks(query: String): List<Book> {
        Log.d("BooksApp", "getBooks: $query")
        return try {
            val bookIDs = booksApiService.getBookIDs(query)
            Log.d("BooksApp", bookIDs.toString())

            bookIDs.items.mapNotNull { id ->
                Log.d("BooksApp", "Fetching volume: ${id.id}")
                try {
                    val volume = booksApiService.getBookThumbnails(id.id)
                    val thumbnailUrl = volume.volumeInfo.imageLinks
                        ?.thumbnail
                        ?.replace("http://", "https://")

                    thumbnailUrl?.let { Book(id.id, it) }
                } catch (e: HttpException) {
                    Log.e("BooksApp", "Volume request failed for ${id.id}", e)
                    null
                } catch (e: SerializationException) {
                    Log.e("BooksApp", "Volume response was missing expected data for ${id.id}", e)
                    null
                }
            }
        } catch (e: HttpException) {
            Log.e("BooksApp", "Request failed", e)
            Log.e("BooksApp", "Code = ${e.code()}")
            Log.e("BooksApp", "Body = ${e.response()?.errorBody()?.string()}")
            emptyList()
        } catch (e: IOException) {
            Log.e("BooksApp", "Network request failed", e)
            emptyList()
        } catch (e: SerializationException) {
            Log.e("BooksApp", "Books response was missing expected data", e)
            emptyList()
        }
    }
}
