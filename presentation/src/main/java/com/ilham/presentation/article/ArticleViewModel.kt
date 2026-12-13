package com.ilham.presentation.article

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import androidx.paging.cachedIn
import com.ilham.domain.usecase.getArticleUseCases
import com.ilham.navigation.ArticleRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class ArticleViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCase: getArticleUseCases
): ViewModel() {

    private val route = savedStateHandle.toRoute<ArticleRoute>()
    val sourceName = route.sourceName

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    val articles = _query
        .debounce(500)
        .flatMapLatest { useCase(route.sourceId, it) }
        .cachedIn(viewModelScope)

    fun onQueryChange(value: String){
        _query.value = value
    }

}