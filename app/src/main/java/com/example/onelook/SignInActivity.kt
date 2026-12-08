package com.example.onelook

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignInActivity : AppCompatActivity() {

    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var passwordToggle: ImageView
    private lateinit var buttonLogin: Button
    private lateinit var buttonGoogle: TextView
    private lateinit var buttonFacebook: TextView
    private lateinit var signUpHelperText: TextView

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userStorage = UserStorage(this)

        email = findViewById(R.id.emailEditText)
        password = findViewById(R.id.passwordEditText)
        passwordToggle = findViewById(R.id.passwordToggle)
        buttonLogin = findViewById(R.id.buttonLogin)
        buttonGoogle = findViewById(R.id.buttonGoogle)
        buttonFacebook = findViewById(R.id.buttonFacebook)
        signUpHelperText = findViewById(R.id.signUpHelperText)

        buttonLogin.setOnClickListener {
            val user = userStorage.getUser()
            val userEmail = email.text.toString().trim()
            val userPassword = password.text.toString()
            if (user != null && userEmail == user.email && userPassword == user.password) {
                userStorage.setLoggedIn(true)
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, R.string.error_sign_in, Toast.LENGTH_SHORT).show()
            }
        }

        passwordToggle.setOnClickListener {
            togglePasswordVisibility()
        }

        buttonGoogle.setOnClickListener { showComingSoon(buttonGoogle) }
        buttonFacebook.setOnClickListener { showComingSoon(buttonFacebook) }

        signUpHelperText.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }

    private fun togglePasswordVisibility() {
        isPasswordVisible = !isPasswordVisible
        password.inputType = if (isPasswordVisible) {
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
        } else {
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
        // після зміни inputType шрифт скидається, тому встановлюємо його знову
        password.typeface = ResourcesCompat.getFont(this, R.font.noto_sans_regular)
        password.setSelection(password.text.length)
        passwordToggle.setImageResource(if (isPasswordVisible) R.drawable.ic_eye else R.drawable.ic_eye_off)
    }

    private fun showComingSoon(button: TextView) {
        Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show()
        button.isEnabled = false
        button.alpha = 0.4f
    }
}
