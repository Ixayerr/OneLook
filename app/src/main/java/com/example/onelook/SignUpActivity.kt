package com.example.onelook

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.Patterns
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
import androidx.core.widget.doAfterTextChanged

class SignUpActivity : AppCompatActivity() {

    private lateinit var name: EditText
    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var passwordToggle: ImageView
    private lateinit var ruleLength: TextView
    private lateinit var ruleCase: TextView
    private lateinit var ruleNumber: TextView
    private lateinit var buttonRegister: Button
    private lateinit var buttonGoogle: TextView
    private lateinit var buttonFacebook: TextView
    private lateinit var loginHelperText: TextView

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userStorage = UserStorage(this)

        name = findViewById(R.id.nameEditText)
        email = findViewById(R.id.emailEditText)
        password = findViewById(R.id.passwordEditText)
        passwordToggle = findViewById(R.id.passwordToggle)
        ruleLength = findViewById(R.id.ruleLength)
        ruleCase = findViewById(R.id.ruleCase)
        ruleNumber = findViewById(R.id.ruleNumber)
        buttonRegister = findViewById(R.id.buttonRegister)
        buttonGoogle = findViewById(R.id.buttonGoogle)
        buttonFacebook = findViewById(R.id.buttonFacebook)
        loginHelperText = findViewById(R.id.loginHelperText)

        buttonRegister.setOnClickListener {
            val userName = name.text.toString().trim()
            val userEmail = email.text.toString().trim()
            val userPassword = password.text.toString()

            if (isNameValid(userName) && isEmailValid(userEmail) && isPasswordValid(userPassword)) {
                userStorage.saveUser(User(userName, userEmail, userPassword))
                userStorage.setLoggedIn(true)
                val intent = Intent(this, MainActivity::class.java)
                // закриваємо Sign In і Sign Up, щоб кнопка "назад" не поверталась на них
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            } else {
                Toast.makeText(this, R.string.error_sign_up, Toast.LENGTH_SHORT).show()
            }
        }

        // підказки під паролем змінюють іконку, коли правило виконано
        password.doAfterTextChanged { text ->
            val value = text.toString()
            updateRule(ruleLength, value.length >= MIN_PASSWORD_LENGTH)
            updateRule(ruleCase, value.any { it.isUpperCase() } && value.any { it.isLowerCase() })
            updateRule(ruleNumber, value.any { !it.isLetter() })
        }

        passwordToggle.setOnClickListener {
            togglePasswordVisibility()
        }

        buttonGoogle.setOnClickListener { showComingSoon(buttonGoogle) }
        buttonFacebook.setOnClickListener { showComingSoon(buttonFacebook) }

        loginHelperText.setOnClickListener {
            finish()
        }
    }

    // тільки великі та маленькі літери
    private fun isNameValid(name: String): Boolean {
        return name.isNotEmpty() && name.all { it.isLetter() }
    }

    private fun isEmailValid(email: String): Boolean {
        return email.isNotEmpty() && email.contains("@") && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun isPasswordValid(password: String): Boolean {
        return password.length >= MIN_PASSWORD_LENGTH
    }

    private fun updateRule(rule: TextView, isDone: Boolean) {
        val icon = if (isDone) R.drawable.ic_check_circle else R.drawable.ic_error_circle
        rule.setCompoundDrawablesRelativeWithIntrinsicBounds(icon, 0, 0, 0)
    }

    private fun togglePasswordVisibility() {
        isPasswordVisible = !isPasswordVisible
        password.inputType = if (isPasswordVisible) {
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
        } else {
            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
        password.typeface = ResourcesCompat.getFont(this, R.font.noto_sans_regular)
        password.setSelection(password.text.length)
        passwordToggle.setImageResource(if (isPasswordVisible) R.drawable.ic_eye else R.drawable.ic_eye_off)
    }

    private fun showComingSoon(button: TextView) {
        Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show()
        button.isEnabled = false
        button.alpha = 0.4f
    }

    companion object {
        private const val MIN_PASSWORD_LENGTH = 8
    }
}
