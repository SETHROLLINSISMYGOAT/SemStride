package com.ebook.presentation.AllBookScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.ebook.presentation.Effects.AnimateShimmer
import com.ebook.presentation.UIComponent.BookCart
import com.ebook.presentation.ViewModel

@Composable
fun AllBooksScreen(
    modifier: Modifier = Modifier,
    navHostController: NavHostController,
    viewModel: ViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.BringAllBooks()
    }

    val res = viewModel.state.value

    when {
        res.isLoading -> {
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                LazyColumn(modifier = modifier.fillMaxSize()) {
                    items(count = 10) {
                        AnimateShimmer()
                    }
                }
            }
        }

        res.error.isNotEmpty() -> {
            Text(text = res.error, modifier = modifier)
        }

        res.items.isNotEmpty() -> {
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                LazyColumn(modifier = modifier.fillMaxSize()) {
                    items(res.items) { item ->
                        BookCart(
                            author = item.bookAuthor,
                            imageUrl = item.image,
                            title = item.bookName,
                            description = item.bookDescription,
                            navController = navHostController,
                            bookUrl = item.bookUrl
                        )
                    }
                }
            }
        }

        else -> {
            Text(text = "No books Available", modifier = modifier)
        }
    }
}