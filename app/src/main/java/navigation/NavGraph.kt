
package com.example.mylibrary.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mylibrary.screens.AddBookScreen
import com.example.mylibrary.screens.BooksListScreen
import com.example.mylibrary.screens.DetailsBookScreen
import com.example.mylibrary.viewmodel.BookViewModel

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    // Спільна ViewModel для всіх екранів
    val bookViewModel: BookViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "books"
    ) {

        // 1. Список книг
        composable("books") {

            BooksListScreen(
                bookViewModel = bookViewModel,

                onBookClick = { bookId ->
                    navController.navigate("details/$bookId")
                },

                onAddClick = {
                    navController.navigate("add")
                }
            )
        }

        // 2. Додавання книги
        composable("add") {

            AddBookScreen(
                bookId = null,
                bookViewModel = bookViewModel,

                onSave = {
                    navController.popBackStack()
                },

                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        // 3. Редагування книги
        composable(
            route = "add/{bookId}",
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val bookId = backStackEntry.arguments?.getInt("bookId")

            if (bookId != null) {
                AddBookScreen(
                    bookId = bookId,
                    bookViewModel = bookViewModel,

                    onSave = {
                        navController.popBackStack()
                    },

                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }
        }

        // 4. Деталі книги
        composable(
            route = "details/{bookId}",
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val bookId = backStackEntry.arguments?.getInt("bookId")

            if (bookId != null) {
                DetailsBookScreen(
                    bookId = bookId,
                    bookViewModel = bookViewModel,

                    onEditClick = { id ->
                        navController.navigate("add/$id")
                    },

                    onDeleteClick = {
                        bookViewModel.deleteBook(bookId)
                        navController.popBackStack()
                    },

                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
