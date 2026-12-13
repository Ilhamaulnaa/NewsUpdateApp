package com.ilham.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class SourceResponse(val sources: List<SourceDto> = emptyList())

@Serializable
data class SourceDto(
    val id: String? = null,
    val name: String = "",
    val description: String = "",
)

@Serializable
data class ArticleResponse(
    val totalResults: Int = 0,
    val articles: List<ArticleDto> = emptyList()
)

@Serializable
data class ArticleDto(
    val title: String? = null,
    val description: String? = null,
    val url: String? = null,
    val urlToImage: String? = null,
    val publishedAt: String? = null,
)