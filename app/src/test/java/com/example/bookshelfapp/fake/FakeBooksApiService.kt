package com.example.bookshelfapp.fake

import com.example.bookshelfapp.model.BooksResponse
import com.example.bookshelfapp.model.ImageLinks
import com.example.bookshelfapp.model.VolumeInfo
import com.example.bookshelfapp.model.VolumeResponse
import com.example.bookshelfapp.network.BooksApiService

class FakeBooksApiService : BooksApiService {

    override suspend fun getBookIDs(query: String): BooksResponse {
        return BooksResponse(FakeDataSource.bookIDs)
    }

    override suspend fun getBookThumbnails(id: String): VolumeResponse {
        return VolumeResponse(
            VolumeInfo(
                ImageLinks(
                    FakeDataSource.getThumbnails(id)
                )
            )
        )
    }
}
