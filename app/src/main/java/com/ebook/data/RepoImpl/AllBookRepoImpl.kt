package com.ebook.data.RepoImpl

import com.ebook.common.BookCategoryModel
import com.ebook.common.BookModel
import com.ebook.common.ResultState
import com.ebook.domain.repo.AllBookRepo
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.ktx.getValue

import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class AllBookRepoImpl @Inject constructor(
    val firebaseDatabase: FirebaseDatabase
) : AllBookRepo {

    override fun getAllBooks(): Flow<ResultState<List<BookModel>>> = callbackFlow {

        trySend(ResultState.Loading)

        val valueEvent = object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val items: List<BookModel> = snapshot.children.mapNotNull { value ->
                    value.getValue(BookModel::class.java)
                }

                trySend(ResultState.Success(items))
            }

            override fun onCancelled(error: DatabaseError) {
                trySend(ResultState.Error(error.toException()))
            }
        }

        firebaseDatabase.reference.child("Books")
            .addValueEventListener(valueEvent)

        awaitClose {
            firebaseDatabase.reference
                .removeEventListener(valueEvent)
        }
    }

    override fun getAllCategory(): Flow<ResultState<List<BookCategoryModel>>> =
        callbackFlow {

            trySend(ResultState.Loading)

            val valueEvent = object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    val items = snapshot.children.mapNotNull {
                        it.getValue(BookCategoryModel::class.java)
                    }

                    trySend(ResultState.Success(items))
                }

                override fun onCancelled(error: DatabaseError) {
                    trySend(ResultState.Error(error.toException()))
                }
            }

            firebaseDatabase.reference.child("BooksCategory")
                .addValueEventListener(valueEvent)

            awaitClose {
                firebaseDatabase.reference
                    .removeEventListener(valueEvent)
            }
        }

    override fun getAllBooksByCategory(category: String): Flow<ResultState<List<BookModel>>> = callbackFlow{
        trySend(ResultState.Loading)

        val valueEvent = object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val items: List<BookModel> = snapshot.children.mapNotNull { value ->
                    val model = value.getValue<BookModel>()
                    if (model != null && model.category == category) model else null
                }

                trySend(ResultState.Success(items))
            }

            override fun onCancelled(error: DatabaseError) {
                trySend(ResultState.Error(error.toException()))
            }
        }

        firebaseDatabase.reference.child("Books")
            .addValueEventListener(valueEvent)

        awaitClose {
            firebaseDatabase.reference
                .removeEventListener(valueEvent)
        }

    }

}