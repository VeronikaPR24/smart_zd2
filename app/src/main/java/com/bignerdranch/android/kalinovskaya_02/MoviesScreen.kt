package com.bignerdranch.android.kalinovskaya_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View

class MoviesScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies_screen)
    }

    fun Back2(view: View) {
        val intent = Intent(this@MoviesScreen, MainScreen::class.java)
        startActivity(intent)
        finish()
    }
}