package com.projs.listviewandspinner

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val movieList = listOf(
            Movie("Inception", "Sci-Fi / Thriller"),
            Movie("The Dark Knight", "Action / Superhero"),
            Movie("Interstellar", "Sci-Fi / Drama"),
            Movie("Toy Story", "Animation / Family"),
            Movie("The Matrix", "Action / Sci-Fi")
        )

        val listView = findViewById<ListView>(R.id.list_view_movies)
        val adapter = MovieAdapter(this, movieList)

        listView.adapter = adapter
    }
}

