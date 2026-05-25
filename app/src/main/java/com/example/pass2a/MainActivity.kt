package com.example.pass2a

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: LocationAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        val locations = listOf(

            Location(
                "Bridge",
                "Sydney, Australia",
                "10/01/2025",
                5f,
                R.drawable.bridge
            ),

            Location(
                "Opera House",
                "Sydney, Australia",
                "15/02/2026",
                4f,
                R.drawable.operahouse
            ),

            Location(
                "University",
                "Melbourne, Australia",
                "22/03/2026",
                3f,
                R.drawable.university
            ),

            Location(
                "Train Station",
                "Melbourne, Australia",
                "11/04/2026",
                2f,
                R.drawable.station
            )
        )

        adapter = LocationAdapter(locations) { selectedLocation ->

            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("location", selectedLocation)
            startActivity(intent)
        }

        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter
    }
}