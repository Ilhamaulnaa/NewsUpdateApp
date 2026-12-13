package com.ilham.domain.repository

import androidx.paging.PagingData
import com.ilham.domain.model.Articles
import com.ilham.domain.model.Source
import kotlinx.coroutines.flow.Flow

interface NewsRepository {

    fun getSources(category: String, query: String): Flow<PagingData<Source>>
    fun getArticles(sourceId: String, query: String): Flow<PagingData<Articles>>

}