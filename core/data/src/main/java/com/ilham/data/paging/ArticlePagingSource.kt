package com.ilham.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ilham.data.remote.NewsApi
import com.ilham.data.remote.toDomain
import com.ilham.domain.model.Articles
import retrofit2.HttpException

class ArticlePagingSource(
    private val api: NewsApi,
    private val sourceId: String,
    private val query: String,
) : PagingSource<Int, Articles>(){

    override fun getRefreshKey(state: PagingState<Int, Articles>): Int? = null

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Articles> {
        val page = params.key ?: 1
        return try {
            val response = api.getArticles(
                sourcesId = sourceId,
                query = query.ifBlank { null },
                page = page,
                pageSize = PAGE_SIZE
            )
            val isLastPage = response.articles.isEmpty() || page * PAGE_SIZE >= response.totalResults
            LoadResult.Page(
                data = response.articles.mapNotNull { it.toDomain() },
                prevKey = null,
                nextKey = if (isLastPage) null else page + 1
            )
        } catch (e: HttpException){
            if (e.code() == 426 && page > 1) LoadResult.Page(emptyList(), null, null)
            else LoadResult.Error(e)
        } catch (e: Exception){
            LoadResult.Error(e)
        }
    }

    companion object{
        const val PAGE_SIZE = 10
    }
}