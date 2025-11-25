package com.example.bookstore.classes
//class Book {
//
//    var id: Int = 0
//    var title: String = ""
//    var pageCount: Int = 0
//    var language: String = ""
//    var isRead: Boolean = false
//    var isFavorite: Boolean = false
//    var imageUri: String? = null
//    var storyBook: String = ""
//    var yearProduct: Int = 0
//
//
//    constructor(
//        title: String,
//        pageCount: Int,
//        language: String,
//        isRead: Boolean = false,
//        isFavorite: Boolean = false,
//        imageUri: String? = null,
//        storyBook: String,
//        yearProduct: Int
//    ) {
//        id = ++comp
//        this.title = title
//        this.pageCount = pageCount
//        this.language = language
//        this.isRead = isRead
//        this.isFavorite = isFavorite
//        this.imageUri = imageUri
//        this.storyBook = storyBook
//        this.yearProduct = yearProduct
//    }
//
//    override fun toString(): String {
//        return "Book(id=$id, title='$title', pageCount=$pageCount, language='$language', " +
//                "isRead=$isRead, isFavorite=$isFavorite, imageUri=$imageUri, " +
//                "storyBook='$storyBook', yearProduct=$yearProduct)"
//    }
//
//    companion object {
//        private var comp = 0
//    }
//}
class Book(
    var title: String,
    var pageCount: Int,
    var language: String,
    var isRead: Boolean = false,
    var isFavorite: Boolean = false,
    var imageUri: String? = null,
    var storyBook: String,
    var yearProduct: Int
) {
    var id: Int

    init {
        id = ++comp // عداد تلقائي لكل كتاب جديد
    }

    companion object {
        private var comp = 0 // عداد يبدأ من 0 عند تشغيل التطبيق
    }
}