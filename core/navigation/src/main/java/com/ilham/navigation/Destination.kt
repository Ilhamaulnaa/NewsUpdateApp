package com.ilham.navigation

import kotlinx.serialization.Serializable

@Serializable
object CategoryRoute
@Serializable
data class SourceRoute(val category: String)
@Serializable
data class ArticleRoute(val sourceId: String, val sourceName: String)
@Serializable
data class DetailRoute(val url: String, val title: String)