package com.ilham.data.repository

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.ilham.data.paging.ArticlePagingSource
import com.ilham.data.paging.SourcePagingSource
import com.ilham.data.remote.NewsApi
import com.ilham.data.remote.toDomain
import com.ilham.domain.model.Articles
import com.ilham.domain.model.Source
import com.ilham.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NewsRepositoryImpl @Inject constructor(
    private val api: NewsApi
): NewsRepository {

    private val sourceCache = mutableMapOf<String, List<Source>>()

    override fun getSources(category: String, query: String): Flow<PagingData<Source>> =
        Pager(PagingConfig(pageSize = 10, initialLoadSize = 10)){
            SourcePagingSource(
                loadAll = {
                    sourceCache[category] ?: api.getSources(category).sources
                        .mapNotNull { it.toDomain() }
                        .also {
                            Log.d("DEBUG_SOURCE", "berhasil load=${it.size}")
                            if (it.isNotEmpty()) sourceCache[category] = it
                        }
                },
                query = query
            )
        }.flow
    
    override fun getArticles(sourceId: String, query: String): Flow<PagingData<Articles>> =
        Pager(PagingConfig(pageSize = ArticlePagingSource.PAGE_SIZE, initialLoadSize = ArticlePagingSource.PAGE_SIZE)){
            ArticlePagingSource(
                api = api,
                sourceId = sourceId,
                query = query
            )
        }.flow

}

