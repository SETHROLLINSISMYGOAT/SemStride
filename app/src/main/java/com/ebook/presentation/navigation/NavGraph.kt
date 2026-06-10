package com.ebook.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ebook.presentation.HomeScreen.HomeScreen
import com.ebook.presentation.UIComponent.PdfViewerScreen
import com.ebook.presentation.AllBooksByCategory.BooksByCategoryScreen

@Composable
fun NavGraph(navHostController: NavHostController) {
    NavHost(
        navController = navHostController,
        startDestination = HOME_ROUTE
    ) {
        composable(HOME_ROUTE) {
            HomeScreen(navHostController = navHostController)
        }

        composable(BOOKS_BY_CATEGORY_ROUTE) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            BooksByCategoryScreen(category = category, navHostController = navHostController)
        }

        composable(SHOW_PDF_ROUTE) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url") ?: ""
            PdfViewerScreen(url = url)
        }
    }

}