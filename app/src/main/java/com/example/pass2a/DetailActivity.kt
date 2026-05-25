package com.example.pass2a

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val location =
            intent.getSerializableExtra("location") as Location

        val imageView = findViewById<ImageView>(R.id.detailImage)
        val title = findViewById<TextView>(R.id.detailTitle)
        val place = findViewById<TextView>(R.id.detailPlace)
        val date = findViewById<TextView>(R.id.detailDate)
        val ratingBar = findViewById<RatingBar>(R.id.detailRating)

        location?.let {

            imageView.setImageResource(it.imageRes)
            title.text = it.name
            place.text = it.place
            date.text = it.visitDate
            ratingBar.rating = it.rating
        }
    }
}