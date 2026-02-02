/*
STUDENT NUMBER:ST10479952
FULL NAME:Mulanga Matenzhe
*/
package com.example.bookreview

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        val titles = ArrayList<String>()
        val authors = ArrayList<String>()
        val ratings = ArrayList<Int>()
        val comments = ArrayList<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etAuthor = findViewById<EditText>(R.id.etAuthor)
        val etRating = findViewById<EditText>(R.id.etRating)
        val etComment = findViewById<EditText>(R.id.etComment)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnView = findViewById<Button>(R.id.btnView)
        val btnExit = findViewById<Button>(R.id.btnExit)

        // ADD BOOK BUTTON
        btnAdd.setOnClickListener {

            if (
                etTitle.text.isEmpty() ||
                etAuthor.text.isEmpty() ||
                etRating.text.isEmpty() ||
                etComment.text.isEmpty()
            ) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val title = etTitle.text.toString()
            val author = etAuthor.text.toString()
            val rating = etRating.text.toString().toInt()
            val comment = etComment.text.toString()

            titles.add(title)
            authors.add(author)
            ratings.add(rating)
            comments.add(comment)

            Toast.makeText(this, "Book Added", Toast.LENGTH_SHORT).show()

            etTitle.text.clear()
            etAuthor.text.clear()
            etRating.text.clear()
            etComment.text.clear()
        }

        // GO TO DETAILED VIEW
        btnView.setOnClickListener {
            val intent = Intent(this, DetailedActivity::class.java)
            startActivity(intent)
        }

        // EXIT APP
        btnExit.setOnClickListener {
            finish()
        }
    }
}
