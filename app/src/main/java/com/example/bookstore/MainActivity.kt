package com.example.bookstore

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bookstore.adapter.BookAdapter
import com.example.bookstore.classes.Book
import com.example.bookstore.service.BookService
import com.google.android.material.appbar.MaterialToolbar


class MainActivity : AppCompatActivity() {
    private lateinit var books: BookService
    private lateinit var adapter: BookAdapter
    private lateinit var listBooks:RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        listBooks=findViewById(R.id.rvBooks)

        val btnAdd=findViewById<Button>(R.id.btnAddBook)

        btnAdd.setOnClickListener {
            val intent= Intent(this, AddBookActivity::class.java)
            startActivityForResult(intent, 1)

        }

        books=BookService.instance!!
        if (books.findAllBook().isEmpty()) {
            val imgUri = "android.resource://${applicationContext.packageName}/${R.drawable.book_harrypotter}"
            val book_hobbit = "android.resource://${applicationContext.packageName}/${R.drawable.book_hobbit}"
            books.addBook(Book(title = "Harry Potter", pageCount = 200, language = "Englais", storyBook="Magic story", yearProduct = 2000, imageUri = imgUri))
            books.addBook(Book(title = "The Hobbit", pageCount = 310, language = "Englais", storyBook="Adventure story", yearProduct = 1937,imageUri=book_hobbit))
        }
        adapter = BookAdapter(this, books.findAllBook())
        listBooks.layoutManager = LinearLayoutManager(this)
        listBooks.adapter = adapter


        val animation = android.view.animation.AnimationUtils.loadAnimation(this, R.anim.fade_scale)
        val controller = android.view.animation.LayoutAnimationController(animation)
        controller.delay = 0.25f
        controller.order = android.view.animation.LayoutAnimationController.ORDER_NORMAL

        listBooks.layoutAnimation = controller
        listBooks.scheduleLayoutAnimation()



    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1 && resultCode == Activity.RESULT_OK) {
            adapter.notifyDataSetChanged()
        }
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
        listBooks.scheduleLayoutAnimation()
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


