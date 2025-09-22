package com.eniecole.mvvmeni.vm

import androidx.lifecycle.ViewModel
import com.eniecole.mvvmeni.model.Book
import com.eniecole.mvvmeni.model.BooksRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ListBooksVM @Inject constructor(booksRepository: BooksRepository): ViewModel() {
    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books : StateFlow<List<Book>> = _books

    init {
        _books.value = booksRepository.getBooks()
    }
}