package com.projs.listviewandspinner

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MovieAdapter (context: Context, private val movies: List<Movie>):
        ArrayAdapter<Movie>(context,0,movies){
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            var view: View
            var viewHolder:ViewHolder
            if(convertView==null)
            {
                view= LayoutInflater.from(context).inflate(R.layout.list_item_movie,parent,false)
                viewHolder = ViewHolder(view)
                view.tag = viewHolder
            }
            else {
                view = convertView
                viewHolder = view.tag as ViewHolder
            }
        val currentMovie = movies[position]
        viewHolder.titleText.text = currentMovie.title
        viewHolder.genreText.text = currentMovie.genre

        viewHolder.playButton.setOnClickListener {
            Toast.makeText(context, "Playing: ${currentMovie.title}", Toast.LENGTH_SHORT).show()
    }
        return view
}

    annotation class viewHolder

    class ViewHolder(view: View) {
        val titleText = view.findViewById<TextView>(R.id.text_title)
        val genreText = view.findViewById<TextView>(R.id.text_genre)
        val playButton = view.findViewById<Button>(R.id.button_play)
    }
}
