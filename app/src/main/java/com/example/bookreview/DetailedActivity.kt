package com.example.bookreview

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed)

        val txtResult = findViewById<TextView>(R.id.txtResult)
        val btnShow = findViewById<Button>(R.id.btnShow)
        val btnAverage = findViewById<Button>(R.id.btnAverage)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // 1) SHOW BOOKS USING LOOP
        btnShow.setOnClickListener {

            val output = StringBuilder()

            for (i in MainActivity.titles.indices) {
                output.append(
                    "Title: ${MainActivity.titles[i]}\n" +
                            "Author: ${MainActivity.authors[i]}\n" +
                            "Rating: ${MainActivity.ratings[i]}\n" +
                            "Comment: ${MainActivity.comments[i]}\n\n"
                )
            }

            txtResult.text = output.toString()
        }

        // 2) CALCULATE AVERAGE USING LOOP
        btnAverage.setOnClickListener {

            var total = 0

            for (r in MainActivity.ratings) {
                total += r
            }

            val average = total.toDouble() / MainActivity.ratings.size
            txtResult.text = "Average Rating: %.2f".format(average)
        }

        // 3) BACK TO MAIN SCREEN
        btnBack.setOnClickListener {
            finish()
        }
    }
}
