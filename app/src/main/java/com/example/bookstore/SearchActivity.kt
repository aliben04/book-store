package com.example.bookstore

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bookstore.adapter.BookAdapter
import com.example.bookstore.service.BookService
import com.google.android.material.appbar.MaterialToolbar

class SearchActivity : AppCompatActivity() {
    private lateinit var search: EditText
    private lateinit var listBooks: RecyclerView
    private lateinit var books: BookService
    private lateinit var adapter: BookAdapter
    private lateinit var btn_search: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        search=findViewById(R.id.search)
        btn_search=findViewById(R.id.btn_search)
        listBooks=findViewById(R.id.rvBooks)

        books= BookService.instance!!

        btn_search.setOnClickListener { afficher() }

    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return super.onCreateOptionsMenu(menu)
    }
    fun afficher(){
        val search_=search.text.toString()

        val newList = books.findAllBook().filter {
            it.title.contains(search_, ignoreCase = true)
        }
        if (newList.isEmpty()) {
            Toast.makeText(this, "No books found", Toast.LENGTH_SHORT).show()
        }
        adapter=BookAdapter(this, newList)
        listBooks.layoutManager = LinearLayoutManager(this)
        listBooks.adapter= adapter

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