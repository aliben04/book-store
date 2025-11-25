package com.example.bookstore.dao

import com.example.bookstore.classes.Book

interface IDao<T> {
    fun addBook(o : T) : Boolean
    fun deleteBook(o : T) : Boolean
    fun updateBook (o : T) : Boolean
    fun findByIdBook(id : Int) : Book?
    fun findAllBook() : List<T>
}