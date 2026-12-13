package com.ilham.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ilham.domain.model.Source

class SourcePagingSource(
    private val loadAll: suspend () -> List<Source>,
    private val query: String,
) : PagingSource<Int, Source>(){

    override fun getRefreshKey(state: PagingState<Int, Source>): Int? = null

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Source> {
        val offset = params.key ?: 0
        return try {
            val filtered = loadAll().filter { it.name.contains(query, ignoreCase = true) }
            val end = minOf(offset + params.loadSize, filtered.size)
            LoadResult.Page(
                data = if (offset < end) filtered.subList(offset, end) else emptyList(),
                prevKey = null,
                nextKey = if (end >= filtered.size) null else end
            )
        } catch (e: Throwable){
            LoadResult.Error(e)
        }
    }
}