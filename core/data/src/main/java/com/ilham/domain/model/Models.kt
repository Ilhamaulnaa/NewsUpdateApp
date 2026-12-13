package com.ilham.domain.model

data class Source(
    val id: String,
    val name: String,
    val description: String
)

data class Articles(
    val title: String,
    val description: String?,
    val url: String,
    val imageUrl: String?,
    val publishedAt: String?,
)