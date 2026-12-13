package com.ilham.presentation.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.ilham.common.toMessage

@Composable
fun <T : Any> PagingList(
    items: LazyPagingItems<T>,
    emptyText: String,
    itemContent: @Composable (T) -> Unit,
) {
    val refresh = items.loadState.refresh
    when {
        refresh is LoadState.Loading && items.itemCount == 0 ->
            CenterBox { CircularProgressIndicator() }

        refresh is LoadState.Error && items.itemCount == 0 ->
            CenterBox {
                Text(
                    refresh.error.toMessage(),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = { items.retry() }
                ) {
                    Text("Coba lagi")
                }
            }

        refresh is LoadState.NotLoading && items.loadState.append.endOfPaginationReached && items.itemCount == 0 ->
            CenterBox { Text(emptyText) }

        else -> LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(items.itemCount) { index ->
                items[index]?.let { itemContent(it) }
            }
            when (val append = items.loadState.append) {
                is LoadState.Loading -> item {
                    CenterBox(Modifier.padding(16.dp)) { CircularProgressIndicator() }
                }
                is LoadState.Error -> item {
                    CenterBox {
                        Text(append.error.toMessage())
                        TextButton(onClick = { items.retry() }) { Text("Coba lagi") }
                    }
                }
                else -> Unit
            }
        }
    }
}

@Composable
private fun CenterBox(
    modifier: Modifier = Modifier.fillMaxSize(),
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        content = content,
    )
}

@Composable
fun SearchBox(query: String, onChange: (String) -> Unit, hint: String) {
    OutlinedTextField(
        value = query,
        onValueChange = onChange,
        placeholder = { Text(hint) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
    )
}