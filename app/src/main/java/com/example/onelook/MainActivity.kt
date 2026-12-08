package com.example.onelook

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var greetingText: TextView
    private lateinit var buttonLogOut: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userStorage = UserStorage(this)

        greetingText = findViewById(R.id.greetingText)
        buttonLogOut = findViewById(R.id.buttonLogOut)

        val user = userStorage.getUser()
        greetingText.text = getString(R.string.greeting, user?.name ?: "")

        buttonLogOut.setOnClickListener {
            userStorage.setLoggedIn(false)
            startActivity(Intent(this, SignInActivity::class.java))
            finish()
        }
    }
}
