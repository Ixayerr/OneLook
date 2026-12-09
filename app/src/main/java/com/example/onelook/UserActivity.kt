package com.example.onelook

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

// збережена активність користувача за сьогодні
data class UserActivity(
    val id: Int,
    @StringRes val title: Int,
    @DrawableRes val icon: Int,
    val durationMinutes: Int,
    val progress: Int
) {
    val isCompleted: Boolean
        get() = progress >= 100
}
