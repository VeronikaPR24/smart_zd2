package com.bignerdranch.android.kalinovskaya_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View

class MainScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_screen)
    }

    fun Obsu1(view: View) {
        val intent = Intent(this@MainScreen, ChatListScreen::class.java)
        startActivity(intent)
        finish()
    }
    fun Obsu2(view: View) {
        val intent = Intent(this@MainScreen, ChatListScreen::class.java)
        startActivity(intent)
        finish()
    }
    fun Isbr(view: View) {
        val intent = Intent(this@MainScreen, MoviesScreen::class.java)
        startActivity(intent)
        finish()
    }
}