package com.example.ecosphereai.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.ecosphereai.data.Activity

class ActivityViewModel : ViewModel() {
    private val _activities = mutableStateListOf<Activity>()
    val activities: List<Activity> get() = _activities

    val totalWasteSaved: Double
        get() = _activities
            .filter { it.type == "waste" }
            .sumOf { it.amount }

    val totalMealsSaved: Double
        get() = _activities
            .filter { it.type == "food" }
            .sumOf { it.amount }

    val totalItemsReused: Double
        get() = _activities
            .filter { it.type == "quest" }
            .sumOf { it.amount }

    val totalCarbonSaved: Double
        get() = _activities
            .filter { it.type == "carbon" }
            .sumOf { it.amount }

    val totalEcoScore: Double
        get() = totalWasteSaved + totalMealsSaved + totalItemsReused + totalCarbonSaved

    fun addActivity(
        type: String,
        title: String,
        amount: Double,
        unit: String,
        description: String
    ) {
        _activities.add(
            Activity(
                type = type,
                title = title,
                amount = amount,
                unit = unit,
                description = description
            )
        )
    }

    fun getAllActivities(): List<Activity> = _activities.sortedByDescending { it.timestamp }
}