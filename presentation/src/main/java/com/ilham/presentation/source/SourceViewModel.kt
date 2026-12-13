package com.ilham.presentation.source

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import androidx.paging.cachedIn
import com.ilham.domain.usecase.getSourceUseCases
import com.ilham.navigation.SourceRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class SourceViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCase: getSourceUseCases
): ViewModel() {

    val category = savedStateHandle.toRoute<SourceRoute>().category

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    val sources = _query
        .debounce(300)
        .flatMapLatest { useCase(category, it) }
        .cachedIn(viewModelScope)

    fun onQueryChange(value: String){
        _query.value = value
    }
}