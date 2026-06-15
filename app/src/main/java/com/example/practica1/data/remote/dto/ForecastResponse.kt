package com.example.practica1.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ForecastResponse(
    val current: CurrentWeather
)

data class CurrentWeather(
    @SerializedName("temperature_2m") val temperature: Double,
    @SerializedName("relative_humidity_2m") val humidity: Int,
    @SerializedName("weather_code") val weatherCode: Int
)
