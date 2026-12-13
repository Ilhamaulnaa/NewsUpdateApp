package com.ilham.domain.usecase

import com.ilham.domain.repository.NewsRepository
import javax.inject.Inject

class getSourceUseCases @Inject constructor(
    private val repository: NewsRepository
){
    operator fun invoke(category: String, query: String) = repository.getSources(
        category = category,
        query = query.trim()
    )
}

class getArticleUseCases @Inject constructor(
    private val repository: NewsRepository
){
    operator fun invoke(sourceId: String, query: String) = repository.getArticles(
        sourceId = sourceId,
        query = query.trim()
    )
}