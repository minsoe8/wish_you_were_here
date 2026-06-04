package com.example.pass2a

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LocationAdapter(
    private val locations: List<Location>,
    private val onClick: (Location, Int) -> Unit
) : RecyclerView.Adapter<LocationAdapter.LocationViewHolder>() {

    class LocationViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val image: ImageView = view.findViewById(R.id.itemImage)
        val title: TextView = view.findViewById(R.id.itemTitle)
        //val rating: RatingBar = view.findViewById(R.id.itemRating)
        val ratingText: TextView = view.findViewById(R.id.ratingText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_location, parent, false)

        return LocationViewHolder(view)
    }

    override fun onBindViewHolder(holder: LocationViewHolder, position: Int) {

        val location = locations[position]

        holder.image.setImageResource(location.imageRes)
        holder.title.text = location.name
        //holder.rating.rating = location.rating
        holder.ratingText.text = location.rating.toInt().toString()

        holder.itemView.setOnClickListener {
            onClick(location, position)
        }
    }

    override fun getItemCount(): Int = locations.size
}