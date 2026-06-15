package com.example.practica1.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object WeatherApiClient {
    private val geocodingRetrofit = Retrofit.Builder()
        .baseUrl("https://geocoding-api.open-meteo.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val forecastRetrofit = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val geocodingApi: GeocodingApi = geocodingRetrofit.create(GeocodingApi::class.java)
    val forecastApi: ForecastApi = forecastRetrofit.create(ForecastApi::class.java)
}
