package com.ilham.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {

    @GET("v2/top-headlines/sources")
    suspend fun getSources(
        @Query("category") category: String
    ): SourceResponse

    @GET("v2/everything")
    suspend fun getArticles(
        @Query("sources") sourcesId: String,
        @Query("q") query: String?,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int
    ): ArticleResponse

}