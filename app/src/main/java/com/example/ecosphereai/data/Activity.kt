package com.example.ecosphereai.data

data class Activity(
    val id: Long = System.currentTimeMillis(),
    val type: String,
    val title: String,
    val amount: Double,
    val unit: String,
    val description: String,
    val timestamp: Long = System.currentTimeMillis()
)