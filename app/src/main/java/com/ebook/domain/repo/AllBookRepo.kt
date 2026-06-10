package com.ebook.domain.repo

import com.ebook.common.BookCategoryModel
import com.ebook.common.BookModel
import com.ebook.common.ResultState
import kotlinx.coroutines.flow.Flow

interface AllBookRepo {
    fun getAllBooks() : Flow<ResultState<List<BookModel>>>
    fun getAllCategory() : Flow<ResultState<List<BookCategoryModel>>>
    fun getAllBooksByCategory(category: String) : Flow<ResultState<List<BookModel>>>
}