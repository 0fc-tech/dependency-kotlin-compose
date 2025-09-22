package com.eniecole.mvvmeni.model

import com.eniecole.mvvmeni.model.Book
import javax.inject.Inject

class BooksRepository @Inject constructor(){
    private val books :List<Book> = listOf(
        Book("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565"),
        Book("To Kill a Mockingbird", "Harper Lee", "9780061120084"),
        Book("1984", "George Orwell", "9780451524935"),
        Book("Pride and Prejudice", "Jane Austen", "9780141439518"),
        Book("The Catcher in the Rye", "J.D. Salinger", "9780316769488")
    )

    fun getBooks(): List<Book> {
        return books
    }
}