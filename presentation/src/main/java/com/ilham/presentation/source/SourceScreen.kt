package com.ilham.presentation.source

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.compose.collectAsLazyPagingItems
import com.ilham.domain.model.Source
import com.ilham.presentation.common.PagingList
import com.ilham.presentation.common.SearchBox

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SourceScreen(
    onSourceClick: (Source) -> Unit,
    viewModel: SourceViewModel = hiltViewModel(),
) {
    val query by viewModel.query.collectAsStateWithLifecycle()
    val sources = viewModel.sources.collectAsLazyPagingItems()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Sumber: ${viewModel.category}")
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            SearchBox(
                query = query,
                onChange = viewModel::onQueryChange,
                hint = "Cari sumber berita"
            )
            PagingList(sources, emptyText = "Sumber tidak ditemukan") { source ->
                Card(
                    onClick = { onSourceClick(source) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            source.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            source.description,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}