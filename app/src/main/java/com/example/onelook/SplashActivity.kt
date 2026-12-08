package com.example.onelook

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    private val viewModel: SplashViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Activity тільки слухає ViewModel і відкриває потрібний екран
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.destination.collect { destination ->
                    if (destination != null) {
                        openScreen(destination)
                    }
                }
            }
        }
    }

    private fun openScreen(destination: SplashDestination) {
        val screen = when (destination) {
            SplashDestination.ONBOARDING -> OnboardingActivity::class.java
            SplashDestination.SIGN_IN -> SignInActivity::class.java
            SplashDestination.MAIN -> MainActivity::class.java
        }
        startActivity(Intent(this, screen))
        finish()
    }
}
