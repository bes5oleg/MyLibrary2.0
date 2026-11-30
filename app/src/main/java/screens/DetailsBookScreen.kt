package com.example.mylibrary.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mylibrary.viewmodel.BookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsBookScreen(
    bookId: Int,
    bookViewModel: BookViewModel,
    onEditClick: (Int) -> Unit,
    onDeleteClick: () -> Unit,
    onBackClick: () -> Unit
) {
    val books by bookViewModel.books.collectAsState()
    val book = books.find { it.id == bookId }

    if (book == null) {
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Інформація про книгу")
                },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("Назад")
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = book.title,
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Автор: ${book.author}",
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "Рік видання: ${book.year}",
                style = MaterialTheme.typography.bodyLarge
            )

            HorizontalDivider()

            Text(
                text = "Рейтинг книги",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (star in 1..5) {
                    IconButton(
                        onClick = {
                            bookViewModel.updateRating(
                                bookId,
                                star.toFloat()
                            )
                        }
                    ) {
                        Icon(
                            imageVector = if (star <= book.rating)
                                Icons.Filled.Star
                            else
                                Icons.Outlined.StarBorder,

                            contentDescription = "Оцінити на $star із 5",

                            tint = if (star <= book.rating)
                                Color(0xFFFFB300)
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant,

                            modifier = Modifier.size(36.dp)
                        )
                    }
                }
            }

            Text(
                text = if (book.rating == 0f)
                    "Ще не оцінено"
                else
                    "Оцінка: ${book.rating.toInt()} / 5",

                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.align(
                    Alignment.CenterHorizontally
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Кнопка редагування
            Button(
                onClick = { onEditClick(bookId) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Редагувати")
            }

            // Кнопка видалення
            OutlinedButton(
                onClick = onDeleteClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Видалити")
            }
        }
    }
}