package com.example.onelook

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var buttonNext: ImageButton
    private lateinit var buttonSkip: TextView
    private lateinit var indicators: List<View>

    private val items = listOf(
        OnboardingItem(R.drawable.onboarding_1, R.string.onboarding_title_1, R.string.onboarding_text_1),
        OnboardingItem(R.drawable.onboarding_2, R.string.onboarding_title_2, R.string.onboarding_text_2),
        OnboardingItem(R.drawable.onboarding_3, R.string.onboarding_title_3, R.string.onboarding_text_3)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboarding)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewPager = findViewById(R.id.viewPager)
        buttonNext = findViewById(R.id.buttonNext)
        buttonSkip = findViewById(R.id.buttonSkip)
        indicators = listOf(
            findViewById(R.id.indicator1),
            findViewById(R.id.indicator2),
            findViewById(R.id.indicator3)
        )

        viewPager.adapter = OnboardingAdapter(items)
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateIndicators(position)
            }
        })

        buttonNext.setOnClickListener {
            if (viewPager.currentItem == items.lastIndex) {
                finishOnboarding()
            } else {
                viewPager.currentItem = viewPager.currentItem + 1
            }
        }

        buttonSkip.setOnClickListener {
            finishOnboarding()
        }
    }

    private fun updateIndicators(position: Int) {
        indicators.forEachIndexed { index, indicator ->
            val background = if (index == position) R.drawable.indicator_active else R.drawable.indicator_inactive
            indicator.setBackgroundResource(background)
        }
    }

    // запам'ятовуємо, що онбординг переглянуто, і переходимо на Sign In
    private fun finishOnboarding() {
        UserStorage(this).setOnboardingSeen(true)
        startActivity(Intent(this, SignInActivity::class.java))
        finish()
    }
}
