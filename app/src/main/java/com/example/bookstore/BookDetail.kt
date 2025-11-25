package com.example.bookstore

import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.bookstore.classes.Book
import com.example.bookstore.databinding.ActivityBookDetailBinding
import com.example.bookstore.service.BookService
import com.google.android.material.appbar.MaterialToolbar

class BookDetail : AppCompatActivity() {
    private lateinit var binding: ActivityBookDetailBinding
    private lateinit var image: ImageView
    private lateinit var book_name: TextView
    private lateinit var nbr_page:TextView
    private lateinit var lang_book:TextView
    private lateinit var year:TextView
    private lateinit var story:TextView
    lateinit var bookService: BookService
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        image = binding.image
        book_name = binding.bookName
        nbr_page = binding.nbrPage
        lang_book = binding.langBook
        year = binding.year
        story = binding.story

        val idInt = intent.getIntExtra("id", -1)
        if (idInt == -1) {
            Toast.makeText(this, "Invalid book id", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        bookService = BookService.instance!!
        val book = bookService.findByIdBook(idInt)
        if (book == null) {
            Toast.makeText(this, "Book not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        book_name.text = book.title
        nbr_page.text = book.pageCount.toString()
        lang_book.text = book.language
        year.text = book.yearProduct.toString()
        story.text = book.storyBook

        val imageUri = book.imageUri
        if (!imageUri.isNullOrEmpty()) {
            try {
                val uri = Uri.parse(imageUri)
                image.setImageURI(uri)
            } catch (e: Exception) {
                e.printStackTrace()
                image.setImageResource(R.drawable.book_harrypotter)
            }
        } else {
            image.setImageResource(R.drawable.book_harrypotter)
        }

    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (item.itemId == android.R.id.home) {
            finish()
            true
        } else {
            super.onOptionsItemSelected(item)
        }
    }

}
