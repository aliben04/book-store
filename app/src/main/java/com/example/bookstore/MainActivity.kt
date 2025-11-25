package com.example.bookstore

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.bookstore.adapter.BookAdapter
import com.example.bookstore.classes.Book
import com.example.bookstore.service.BookService
import com.google.android.material.appbar.MaterialToolbar


class MainActivity : AppCompatActivity() {
    private lateinit var books: BookService
    private lateinit var adapter: BookAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val listBooks=findViewById<ListView>(R.id.lvBooks)

        val btnAdd=findViewById<Button>(R.id.btnAddBook)

        btnAdd.setOnClickListener {
            val intent= Intent(this, AddBookActivity::class.java)
            startActivity(intent)

        }

        books=BookService.instance!!
        if (books.findAllBook().isEmpty()) {
            val imgUri = "android.resource://${applicationContext.packageName}/${R.drawable.book_harrypotter}"
            val book_hobbit = "android.resource://${applicationContext.packageName}/${R.drawable.book_hobbit}"
            books.addBook(Book(title = "Harry Potter", pageCount = 200, language = "Englais", storyBook="Magic story", yearProduct = 2000, imageUri = imgUri))
            books.addBook(Book(title = "The Hobbit", pageCount = 310, language = "Englais", storyBook="Adventure story", yearProduct = 1937,imageUri=book_hobbit))
        }
        adapter=BookAdapter(this, books.findAllBook())
        listBooks.adapter= adapter



    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_book_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.search -> {
                val intent = Intent(this, SearchActivity::class.java)
                startActivity(intent)
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }
    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }
    fun editBook(book: Book) {
        val intent = Intent(this, EditBookActivity::class.java)
        intent.putExtra("book_id", book.id)
        startActivity(intent)
    }

    fun deleteBook(book: Book) {
        val dialog = AlertDialog.Builder(this)
        dialog.setTitle("Delete Book")
        dialog.setMessage("Are you sure you want to delete this book?")

        dialog.setPositiveButton("Delete") { _, _ ->
            books.deleteBook(book)
            adapter.notifyDataSetChanged()
            Toast.makeText(this, "Book deleted", Toast.LENGTH_SHORT).show()
        }

        dialog.setNegativeButton("Cancel") { dialogInterface, _ ->
            dialogInterface.dismiss()
        }

        dialog.show()
    }


}


