package com.example.playlistmaker

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class TrackViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    private val trackName: TextView = itemView.findViewById(R.id.top_title)
    private val authorTimeName: TextView = itemView.findViewById(R.id.bottom_title)

    private val image = itemView.findViewById<ImageView>(R.id.track_cover)

    fun bind(model: Track) {
        trackName.text = model.trackName
        authorTimeName.text = model.authorAndTime

        Glide.with(image)
            .load(model.artworkUrl100)
            .placeholder(R.drawable.placeholder)
            .into(image)
    }
}