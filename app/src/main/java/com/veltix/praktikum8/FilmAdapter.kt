package com.veltix.praktikum8

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import coil3.load

class FilmAdapter(
    private val context: Context
) : BaseAdapter() {

    private var data: List<Film> = emptyList()

    fun submit(list: List<Film>) {
        data = list
        notifyDataSetChanged()
    }

    override fun getCount(): Int {
        return data.size
    }

    override fun getItem(position: Int): Film {
        return data[position]
    }

    override fun getItemId(position: Int): Long {
        return data[position].id.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_film, parent, false)

        val film = data[position]

        val ratingText = if (film.rating > 0) {
            "Rating ${film.rating}"
        } else {
            "Belum ada rating"
        }

        view.findViewById<TextView>(R.id.tvTitle).text =
            film.title

        view.findViewById<TextView>(R.id.tvDetail).text =
            "${film.year ?: "-"} • $ratingText"

        view.findViewById<TextView>(R.id.tvCategories).text =
            film.categories.joinToString(" • ") { it.name }

        val ivPoster = view.findViewById<ImageView>(R.id.ivPoster)
        ivPoster.load(film.posterUrl)

        return view
    }
}
