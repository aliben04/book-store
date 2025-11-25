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
import com.example.bookstore.classes.Book
import com.example.bookstore.service.BookService
import com.google.android.material.appbar.MaterialToolbar
import java.io.File
import java.io.FileOutputStream
class AddBookActivity : AppCompatActivity() {

    private var selectedImageUri: Uri? = null
    private lateinit var bookImage: ImageView
    private lateinit var bookTitle: EditText
    private lateinit var pageCount: EditText
    private lateinit var langSpinner: Spinner
    private lateinit var readCheck: CheckBox
    private lateinit var favoriteSwitch: Switch
    private lateinit var year: EditText
    private lateinit var story: EditText
    private lateinit var btnAdd: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_book)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        bookImage = findViewById(R.id.bookImage)
        bookTitle = findViewById(R.id.bookTitle)
        pageCount = findViewById(R.id.pageCount)
        langSpinner = findViewById(R.id.langSpinner)
        readCheck = findViewById(R.id.readCheck)
        favoriteSwitch = findViewById(R.id.favoriteSwitch)
        year = findViewById(R.id.yearProd)
        story = findViewById(R.id.storyBook)
        btnAdd = findViewById(R.id.btn_add)

        btnAdd.setOnClickListener { addBook() }

        val lang = listOf("Arabe", "Englais", "Frensh")
        langSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            lang
        )

        bookImage.setOnClickListener { openGallery() }
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, 100)
    }

    private fun saveImageToInternalStorage(uri: Uri): String? {
        return try {
            val inputStream = contentResolver.openInputStream(uri) ?: return null
            val file = File(filesDir, "book_${System.currentTimeMillis()}.jpg")
            val outputStream = FileOutputStream(file)
            inputStream.copyTo(outputStream)
            inputStream.close()
            outputStream.close()
            file.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {
            data?.data?.let { uri ->
                val savedPath = saveImageToInternalStorage(uri)
                selectedImageUri = savedPath?.let { Uri.fromFile(File(it)) }
                bookImage.setImageURI(selectedImageUri)
            }
        }
    }

    private fun addBook() {
        val titleB = bookTitle.text.toString()
        val nmbrP = pageCount.text.toString()
        if (titleB.isEmpty() || nmbrP.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val read = readCheck.isChecked
        val favorite = favoriteSwitch.isChecked
        val language = langSpinner.selectedItem.toString()
        val yearValue = year.text.toString().toIntOrNull() ?: 0
        val storyValue = story.text.toString()
        val pageCountValue = nmbrP.toInt()

        val newBook = Book(
            title = titleB,
            pageCount = pageCountValue,
            language = language,
            isRead = read,
            isFavorite = favorite,
            imageUri = selectedImageUri?.toString(),
            yearProduct = yearValue,
            storyBook = storyValue
        )

        BookService.instance!!.addBook(newBook)
        Toast.makeText(this, "Book Added!", Toast.LENGTH_SHORT).show()

        setResult(Activity.RESULT_OK)
        finish()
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
