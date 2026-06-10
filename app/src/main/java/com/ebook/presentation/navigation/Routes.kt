package com.ebook.presentation.navigation

import kotlinx.serialization.Serializable
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

sealed class Routes {
    @Serializable
    object HomeScreen
    @Serializable
    data class BooksByCategory(val category: String)
    @Serializable
    data class ShowPdfScreen(val url: String)


}

// Route helpers
const val HOME_ROUTE = "home"
const val BOOKS_BY_CATEGORY_ROUTE = "booksByCategory/{category}"
const val SHOW_PDF_ROUTE = "showPdf/{url}"

fun Routes.BooksByCategory.toRouteString(): String =
    "booksByCategory/${URLEncoder.encode(category, StandardCharsets.UTF_8.toString())}"

fun Routes.ShowPdfScreen.toRouteString(): String =
    "showPdf/${URLEncoder.encode(url, StandardCharsets.UTF_8.toString())}"