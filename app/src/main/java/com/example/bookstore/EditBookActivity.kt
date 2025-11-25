package com.example.bookstore

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bookstore.service.BookService
import com.google.android.material.appbar.MaterialToolbar

class EditBookActivity : AppCompatActivity() {

    private var selectedImageUri: Uri? = null
    private lateinit var bookImage: ImageView
    private lateinit var bookTitle: EditText
    private lateinit var pageCount: EditText
    private lateinit var langSpinner: Spinner
    private lateinit var readCheck: CheckBox
    private lateinit var favoriteSwitch: Switch
    private lateinit var year: EditText
    private lateinit var story: EditText
    private lateinit var btn_update: Button
    private lateinit var bookService: BookService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_book)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // init views
        bookImage = findViewById(R.id.bookImage)
        bookTitle = findViewById(R.id.bookTitle)
        pageCount = findViewById(R.id.pageCount)
        langSpinner = findViewById(R.id.langSpinner)
        readCheck = findViewById(R.id.readCheck)
        favoriteSwitch = findViewById(R.id.favoriteSwitch)
        year = findViewById(R.id.yearProd)
        story = findViewById(R.id.storyBook)
        btn_update = findViewById(R.id.btn_update)
        val lang = listOf("Arabe","Englais","Frensh")
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            lang
        )
        langSpinner.adapter=adapter

        // init service
        bookService = BookService.instance!!

        // get id
        val idInt = intent.getIntExtra("book_id", -1)
        if (idInt == -1) {
            Toast.makeText(this, "Invalid book id", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // get book
        val book = bookService.findByIdBook(idInt)
        if (book == null) {
            Toast.makeText(this, "Book not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Fill UI
        bookTitle.setText(book.title)
        pageCount.setText(book.pageCount.toString())
        year.setText(book.yearProduct.toString())
        story.setText(book.storyBook)

        readCheck.isChecked = book.isRead
        favoriteSwitch.isChecked = book.isFavorite
        val index = lang.indexOf(book.language)
        if (index != -1) {
            langSpinner.setSelection(index)
        }

        // image
        if (book.imageUri != null) {
            selectedImageUri = Uri.parse(book.imageUri)
            bookImage.setImageURI(selectedImageUri)
        }

        // update button action
        btn_update.setOnClickListener {
            book.title = bookTitle.text.toString()
            book.pageCount = pageCount.text.toString().toInt()
            book.yearProduct = year.text.toString().toInt()
            book.storyBook = story.text.toString()
            book.language = langSpinner.selectedItem.toString()
            book.isRead = readCheck.isChecked
            book.isFavorite = favoriteSwitch.isChecked
            book.imageUri = selectedImageUri?.toString()

            Toast.makeText(this, "Book updated!", Toast.LENGTH_SHORT).show()
            finish()
        }
        bookImage.setOnClickListener {
            openGallery()
        }
    }
    fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, 200)
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 200 && resultCode == Activity.RESULT_OK) {
            selectedImageUri = data?.data
            bookImage.setImageURI(selectedImageUri)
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