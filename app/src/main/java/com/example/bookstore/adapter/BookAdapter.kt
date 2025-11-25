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
import androidx.recyclerview.widget.RecyclerView
import com.example.bookstore.BookDetail
import com.example.bookstore.MainActivity
import com.example.bookstore.R
import com.example.bookstore.classes.Book

class BookAdapter(private val activity: Activity,private val  books: List<Book>): RecyclerView.Adapter<BookAdapter.BookViewHolder>() {
    class BookViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){

        val book_name = itemView.findViewById<TextView>(R.id.book_name)
        val image = itemView.findViewById<ImageView>(R.id.image)
        val page_count = itemView.findViewById<TextView>(R.id.nmb_page)
        val lang_book = itemView.findViewById<TextView>(R.id.lang_book)
        val id = itemView.findViewById<TextView>(R.id.id)
    }
    override fun onCreateViewHolder (parent: ViewGroup,viewType: Int
    ): BookViewHolder {
        val view= LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book,parent,false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: BookViewHolder,
        position: Int
    ) {
        val book=books[position]
        holder.book_name.text=book.title
        holder.id.text=book.id.toString()
        holder.page_count.text=book.pageCount.toString()
        holder.lang_book.text=book.language

        book.imageUri?.let { holder.image.setImageURI(Uri.parse(it))
        }?:holder.image.setImageResource(R.drawable.book_harrypotter)

        holder.image.setOnClickListener {
            showImageDialog(book.imageUri)
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, BookDetail::class.java)
            intent.putExtra("id", book.id)
            activity.startActivity(intent)
        }
        holder.itemView.setOnLongClickListener {
            val popup = PopupMenu(activity, holder.itemView)
            popup.menuInflater.inflate(R.menu.book_menu, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu_edit -> {
                        (activity as MainActivity).editBook(book)
                        true
                    }

                    R.id.menu_delete -> {
                        (activity as MainActivity).deleteBook(book)
                        true
                    }

                    else -> false
                }
            }

            popup.show()
            true
        }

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

    override fun getItemCount() = books.size


}


