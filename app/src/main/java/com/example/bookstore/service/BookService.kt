package com.example.bookstore.service

import com.example.bookstore.classes.Book
import com.example.bookstore.dao.IDao

class BookService: IDao<Book> {
    private val book: MutableList<Book>
    init {
        book = ArrayList()
    }

    override fun addBook(o: Book): Boolean {
        return book.add(o)
    }
    override fun deleteBook(o: Book)=book.remove(o)
    override fun findByIdBook(id: Int): Book? {
        return book.find { it.id == id }
    }

    override fun findAllBook()=book


    override fun updateBook(o: Book): Boolean {

        val oldBook = findByIdBook(o.id)

        if (oldBook != null) {

            oldBook.title = o.title
            oldBook.pageCount = o.pageCount
            oldBook.language = o.language
            oldBook.isRead = o.isRead
            oldBook.isFavorite = o.isFavorite
            oldBook.imageUri = o.imageUri
            oldBook.yearProduct=o.yearProduct
            oldBook.storyBook=o.storyBook

            return true
        }
        return false
    }
    companion object{
        var instance: BookService? = null
            get() {
                if (field== null) field= BookService()
                return field
            }
            private set
    }
}