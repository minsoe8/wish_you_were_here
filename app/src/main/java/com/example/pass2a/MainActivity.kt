package com.example.pass2a

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: LocationAdapter

    private val locations = mutableListOf(

        Location(
            "Bridge",
            "Sydney, Australia",
            "10/01/2025",
            1f,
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

    private val editLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == RESULT_OK) {

                val updatedLocation =
                    result.data?.getSerializableExtra("location") as Location

                val index =
                    result.data?.getIntExtra("index", 0) ?: 0

                locations[index] = updatedLocation

                adapter.notifyItemChanged(index)

                Toast.makeText(
                    this,
                    "${updatedLocation.name} updated",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        adapter = LocationAdapter(locations) { selectedLocation, position ->

            val intent = Intent(this, EditActivity::class.java)

            intent.putExtra("location", selectedLocation)
            intent.putExtra("index", position)

            editLauncher.launch(intent)
        }

        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter
    }
}