package com.ilham.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.ilham.presentation.article.ArticleScreen
import com.ilham.presentation.category.CategoryScreen
import com.ilham.presentation.detail.DetailScreen
import com.ilham.presentation.source.SourceScreen

@Composable
fun NewsNavHost(navController: NavHostController = rememberNavController()) {

    NavHost(navController = navController, startDestination = CategoryRoute){
        composable<CategoryRoute>{
            CategoryScreen(
                onClick = { navController.navigate(SourceRoute(it)) }
            )
        }

        composable<SourceRoute>{
            SourceScreen(
                onSourceClick = { navController.navigate(ArticleRoute(it.id, it.name)) }
            )
        }

        composable<ArticleRoute>{
            ArticleScreen(
                onArticleClick = { navController.navigate(DetailRoute(it.url, it.title)) }
            )
        }

        composable<DetailRoute>{ entry ->
            val route = entry.toRoute<DetailRoute>()
            DetailScreen(
                url = route.url,
                title = route.title
            )
        }
    }

}