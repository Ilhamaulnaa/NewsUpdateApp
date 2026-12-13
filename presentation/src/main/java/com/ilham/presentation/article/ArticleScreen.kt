package com.ilham.presentation.article

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.AsyncImage
import com.ilham.domain.model.Articles
import com.ilham.presentation.common.PagingList
import com.ilham.presentation.common.SearchBox

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleScreen(
    onArticleClick: (Articles) -> Unit,
    viewModel: ArticleViewModel = hiltViewModel(),
) {
    val query by viewModel.query.collectAsStateWithLifecycle()
    val articles = viewModel.articles.collectAsLazyPagingItems()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(viewModel.sourceName)
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            SearchBox(
                query = query,
                onChange = viewModel::onQueryChange,
                hint = "Cari artikel"
            )
            PagingList(articles, emptyText = "Artikel tidak ditemukan") { article ->
                Card(
                    onClick = { onArticleClick(article) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    article.imageUrl?.let {
                        AsyncImage(
                            model = it,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxWidth().height(180.dp),
                        )
                    }
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            article.title,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 2
                        )
                        article.description?.let {
                            Text(it, maxLines = 3, overflow = TextOverflow.Ellipsis)
                        }
                        article.publishedAt?.let {
                            Text(it.take(10), style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
}