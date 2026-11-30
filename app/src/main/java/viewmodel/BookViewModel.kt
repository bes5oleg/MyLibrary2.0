
package com.example.mylibrary.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mylibrary.data.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BookViewModel : ViewModel() {

    // Список книг
    private val _books = MutableStateFlow(
        listOf(
            Book(1, "Кобзар", "Тарас Шевченко", 1840, 5f),
            Book(2, "Тіні забутих предків", "Михайло Коцюбинський", 1911, 4f),
            Book(3, "Захар Беркут", "Іван Франко", 1883, 0f)
        )
    )

    val books: StateFlow<List<Book>> = _books.asStateFlow()

    // Наступний ID для нової книги
    private var nextId = 4

    // Додавання книги
    fun addBook(title: String, author: String, year: Int) {
        val newBook = Book(
            id = nextId++,
            title = title,
            author = author,
            year = year
        )

        _books.value = _books.value + newBook
    }

    // Редагування книги
    fun updateBook(
        id: Int,
        title: String,
        author: String,
        year: Int
    ) {
        _books.value = _books.value.map { book ->
            if (book.id == id) {
                book.copy(
                    title = title,
                    author = author,
                    year = year
                )
            } else {
                book
            }
        }
    }

    // Видалення книги
    fun deleteBook(id: Int) {
        _books.value = _books.value.filterNot { it.id == id }
    }

    // Зміна рейтингу
    fun updateRating(id: Int, rating: Float) {
        _books.value = _books.value.map { book ->
            if (book.id == id) {
                book.copy(rating = rating)
            } else {
                book
            }
        }
    }

    // Пошук книги за ID
    fun getBookById(id: Int): Book? {
        return _books.value.find { it.id == id }
    }
}
