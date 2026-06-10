package com.ebook.presentation.CategoryScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.ebook.presentation.Effects.categoryShimmer
import com.ebook.presentation.UIComponent.BookCategoryCard
import com.ebook.presentation.ViewModel

@Composable
fun CategoryScreen(
    viewModel: ViewModel = hiltViewModel(),
    navHostController: NavHostController
) {
    LaunchedEffect(Unit) {
        viewModel.BringCategories()
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        val res = viewModel.state.value

        when {
            res.isLoading -> {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(count = 2),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(count = 10) {
                            categoryShimmer()
                        }
                    }
                }
            }

            res.error.isNotEmpty() -> {
                Text(text = res.error)
            }

            res.category.isNotEmpty() -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(count = 2),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(res.category) { item ->
                        BookCategoryCard(
                            imageUrl = item.categoryImageUrl, // Matches structural typo from screenshot "ctagoryImageurl"
                            category = item.name,
                            navHostController = navHostController
                        )
                    }
                }
            }
        }
    }
}