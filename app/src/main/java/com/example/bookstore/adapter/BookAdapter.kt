package com.example.bookstore.adapter

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import com.example.bookstore.BookDetail
import com.example.bookstore.MainActivity
import com.example.bookstore.R
import com.example.bookstore.classes.Book

class BookAdapter(activity: Activity, book: List<Book>): BaseAdapter() {
    private var books: List<Book>
    private val inflater: LayoutInflater
    private val activity: Activity

    init {
        this.books = book
        this.activity = activity
        inflater = activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
    }

    override fun getCount() = books.size

    override fun getItem(i: Int) = books[i]

    override fun getItemId(p0: Int) = books[p0].id.toLong()

    @SuppressLint("ViewHolder")
    override fun getView(i: Int, convertView: View?, parent: ViewGroup): View {

        val view: View = inflater.inflate(R.layout.item_book, parent, false);
        val book_name = view.findViewById<TextView>(R.id.book_name)
        val image = view.findViewById<ImageView>(R.id.image)
        val page_count = view.findViewById<TextView>(R.id.nmb_page)
        val lang_book = view.findViewById<TextView>(R.id.lang_book)
        val id = view.findViewById<TextView>(R.id.id)

        lang_book.text = books[i].language
        page_count.text = books[i].pageCount.toString()
        id.text = books[i].id.toString()
        book_name.text = books[i].title

        books[i].imageUri?.let { uriString ->
            image.setImageURI(Uri.parse(uriString))
        } ?: image.setImageResource(R.drawable.book_harrypotter)

        view.setOnClickListener {
            val intent = Intent(view.context, BookDetail::class.java)
            intent.putExtra("id", books[i].id)
            view.context.startActivity(intent)
        }

        image.setOnClickListener {showImageDialog(books[i].imageUri)}

        view.setOnLongClickListener {
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.book_menu, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {

                    R.id.menu_edit -> {
                        (view.context as MainActivity).editBook(books[i])
                        true
                    }

                    R.id.menu_delete -> {
                        (view.context as MainActivity).deleteBook(books[i])
                        true
                    }

                    else -> {
                        false
                    }
                }
            }

            popup.show()
            false
        }
        return view
    }

    private fun showImageDialog(imageUri: String?) {
        val dialog = Dialog(activity)

        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_image)

        val img = dialog.findViewById<ImageView>(R.id.image_zoom)

        if (imageUri != null) {
            img.setImageURI(Uri.parse(imageUri))
        } else {
            img.setImageResource(R.drawable.book_harrypotter)
        }

        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        img.setOnClickListener { dialog.dismiss() }

        dialog.show()
    }
}

