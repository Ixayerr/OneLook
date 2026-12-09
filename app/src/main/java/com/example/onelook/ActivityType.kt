package com.example.onelook

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

// тип активності, який користувач може вибрати
data class ActivityType(
    val id: Int,
    @StringRes val name: Int,
    @DrawableRes val icon: Int
)
