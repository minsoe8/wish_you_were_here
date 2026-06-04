package com.example.pass2a


import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.RatingBar
import androidx.appcompat.app.AppCompatActivity

class EditActivity : AppCompatActivity() {

    private lateinit var location: Location

    private var index = 0

    private lateinit var nameEdit: EditText
    private lateinit var placeEdit: EditText
    private lateinit var dateEdit: EditText
    private lateinit var ratingBar: RatingBar

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_edit)

        location =
            intent.getSerializableExtra("location")
                    as Location

        index =
            intent.getIntExtra("index", 0)

        val image =
            findViewById<ImageView>(R.id.imageView)

        nameEdit =
            findViewById(R.id.editName)

        placeEdit =
            findViewById(R.id.editPlace)

        dateEdit =
            findViewById(R.id.editDate)

        ratingBar =
            findViewById(R.id.ratingBar)

        image.setImageResource(location.imageRes)

        nameEdit.setText(location.name)
        placeEdit.setText(location.place)
        dateEdit.setText(location.visitDate)
        ratingBar.rating = location.rating
    }

    override fun onBackPressed() {

        if (nameEdit.text.length < 3) {

            nameEdit.error = "Minimum 3 characters"
            return
        }

        location.name =
            nameEdit.text.toString()

        location.place =
            placeEdit.text.toString()

        location.visitDate =
            dateEdit.text.toString()

        location.rating =
            ratingBar.rating

        val result = Intent()

        result.putExtra(
            "location",
            location
        )

        result.putExtra(
            "index",
            index
        )

        setResult(
            Activity.RESULT_OK,
            result
        )

        super.onBackPressed()
    }
}
