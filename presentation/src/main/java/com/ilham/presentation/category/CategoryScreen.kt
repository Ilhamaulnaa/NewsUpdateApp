package com.ilham.presentation.category

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val categories = listOf(
    "business", "entertainment", "general", "health", "science", "sports", "technology",
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(onClick: (String) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Kategori Berita") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(categories) { category ->
                Card(onClick = { onClick(category) }, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = category.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(20.dp),
                    )
                }
            }
        }
    }
}