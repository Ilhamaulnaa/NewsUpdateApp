package com.ilham.data.remote

import com.ilham.domain.model.Articles
import com.ilham.domain.model.Source

fun SourceDto.toDomain(): Source? =
    id?.let {
        Source(
        id = it,
        name = name,
        description = description
        )
    }

fun ArticleDto.toDomain(): Articles? {
    if (title.isNullOrBlank() || title == "[Removed]" || url.isNullOrBlank()) return null
    return Articles(
        title = title,
        description = description,
        url = url,
        imageUrl = urlToImage,
        publishedAt = publishedAt
    )
}