package com.example.onelook

// репозиторій створює дані, які потім показуються на екранах
class ActivityRepository {

    fun getActivityTypes(): List<ActivityType> = listOf(
        ActivityType(1, R.string.act_running, R.drawable.ic_act_running),
        ActivityType(2, R.string.act_walking, R.drawable.ic_act_walking),
        ActivityType(3, R.string.act_fitness, R.drawable.ic_act_fitness),
        ActivityType(4, R.string.act_yoga, R.drawable.ic_act_yoga),
        ActivityType(5, R.string.act_running, R.drawable.ic_act_running),
        ActivityType(6, R.string.act_rollers, R.drawable.ic_act_rollers),
        ActivityType(7, R.string.act_breathing, R.drawable.ic_act_breathing)
    )

    fun getTodayActivities(): List<UserActivity> = listOf(
        UserActivity(1, R.string.act_walking, R.drawable.ic_act_walking, 132, 100),
        UserActivity(2, R.string.breath_training, R.drawable.ic_act_breathing, 0, 51),
        UserActivity(3, R.string.act_yoga, R.drawable.ic_act_yoga, 132, 100)
    )
}
