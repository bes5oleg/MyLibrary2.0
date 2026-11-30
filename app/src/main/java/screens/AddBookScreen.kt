
package com.example.mylibrary.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.mylibrary.viewmodel.BookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBookScreen(
    bookId: Int?,
    bookViewModel: BookViewModel,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {

    val existingBook = bookId?.let {
        bookViewModel.getBookById(it)
    }

    var title by remember(bookId) {
        mutableStateOf(existingBook?.title ?: "")
    }

    var author by remember(bookId) {
        mutableStateOf(existingBook?.author ?: "")
    }

    var year by remember(bookId) {
        mutableStateOf(existingBook?.year?.toString() ?: "")
    }

    var showErrors by remember(bookId) {
        mutableStateOf(false)
    }

    val currentYear = java.util.Calendar.getInstance()
        .get(java.util.Calendar.YEAR)

    val titleError = title.isBlank()
    val authorError = author.isBlank()
    val yearError = year.toIntOrNull()?.let {
        it !in 1..currentYear
    } ?: true

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (bookId == null) "Додати книгу"
                        else "Редагувати книгу"
                    )
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Назва книги") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = showErrors && titleError,
                supportingText = {
                    if (showErrors && titleError) {
                        Text("Введіть назву книги")
                    }
                }
            )

            OutlinedTextField(
                value = author,
                onValueChange = { author = it },
                label = { Text("Автор") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = showErrors && authorError,
                supportingText = {
                    if (showErrors && authorError) {
                        Text("Введіть ім'я автора")
                    }
                }
            )

            OutlinedTextField(
                value = year,
                onValueChange = { year = it },
                label = { Text("Рік видання") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
                isError = showErrors && yearError,
                supportingText = {
                    if (showErrors && yearError) {
                        Text("Введіть коректний рік (1–$currentYear)")
                    }
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    showErrors = true

                    if (!titleError && !authorError && !yearError) {

                        val parsedYear = year.toInt()

                        if (bookId == null) {
                            bookViewModel.addBook(
                                title.trim(),
                                author.trim(),
                                parsedYear
                            )
                        } else {
                            bookViewModel.updateBook(
                                bookId,
                                title.trim(),
                                author.trim(),
                                parsedYear
                            )
                        }

                        onSave()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (bookId == null)
                        "Додати книгу"
                    else
                        "Зберегти зміни"
                )
            }
        }
    }
}
