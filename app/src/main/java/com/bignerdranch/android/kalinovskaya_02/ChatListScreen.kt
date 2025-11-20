package com.bignerdranch.android.kalinovskaya_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View

class ChatListScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat_list_screen)
    }

    fun Back(view: View) {
        val intent = Intent(this@ChatListScreen, MainScreen::class.java)
        startActivity(intent)
        finish()
    }
}