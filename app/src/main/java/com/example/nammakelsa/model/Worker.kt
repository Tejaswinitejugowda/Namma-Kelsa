package com.example.nammakelsa.model

data class Worker(

    val uid: String = "",

    val name: String = "",

    val phone: String = "",

    val skills: List<String> = emptyList(),

    val dailyWage: String = "",

    val experience: String = "",

    val profileImage: String = "",

    val workImages: List<String> = emptyList(),

    val available: Boolean = true,

    val lat: Double = 0.0,

    val lng: Double = 0.0
)