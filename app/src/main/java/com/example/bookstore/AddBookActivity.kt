package com.example.bookstore

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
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

class AddBookActivity : AppCompatActivity() {
    private var selectedImageUri: Uri? = null
    private lateinit var bookImage: ImageView
    private lateinit var bookTitle: EditText
    private lateinit var pageCount:EditText
    private lateinit var langSpinner : Spinner
    private lateinit var readCheck: CheckBox
    private lateinit var favoriteSwitch: Switch
    private lateinit var year: EditText
    private lateinit var story: EditText

    private lateinit var  btn_add: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_book)
        bookImage=findViewById(R.id.bookImage)
        bookTitle=findViewById(R.id.bookTitle)
        pageCount=findViewById(R.id.pageCount)
        langSpinner=findViewById(R.id.langSpinner)
        readCheck=findViewById(R.id.readCheck)
        favoriteSwitch=findViewById(R.id.favoriteSwitch)
        year=findViewById(R.id.yearProd)
        story=findViewById(R.id.storyBook)
        btn_add=findViewById(R.id.btn_add)

        btn_add.setOnClickListener { add_book() }

        val lang = listOf("Arabe","Englais","Frensh")
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            lang
        )
        langSpinner.adapter=adapter
        bookImage.setOnClickListener{
            openGallery()
        }

    }

    fun add_book(){
        var titleB=bookTitle.text.toString()
        var nmbrP=pageCount.text.toString()
        if(titleB.isEmpty()||nmbrP.isEmpty()){
            Toast.makeText(this,"Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }
        val read = readCheck.isChecked
        val favorite  = favoriteSwitch.isChecked
        val language = langSpinner.selectedItem.toString()
        val year_=year.text.toString().toInt()
        val story_=story.text.toString()
        val pageC = nmbrP.toInt()

        val newBook = Book(
            title = titleB,
            pageCount = pageC,
            language = language,
            isRead = read,
            isFavorite = favorite,
            imageUri = selectedImageUri?.toString(),
            yearProduct =year_ ,
            storyBook = story_
        )
        BookService.instance!!.addBook(newBook)

        Toast.makeText(this, "Book Added!", Toast.LENGTH_SHORT).show()

        finish()



    }
    fun openGallery(){
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, 100)
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {
            selectedImageUri = data?.data
            bookImage.setImageURI(selectedImageUri)
        }
    }
}