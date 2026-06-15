package com.example.practica1.domain

data class WeatherInfo(
    val locationName: String,
    val condition: String,
    val temperatureCelsius: Double,
    val humidityPercent: Int
)
