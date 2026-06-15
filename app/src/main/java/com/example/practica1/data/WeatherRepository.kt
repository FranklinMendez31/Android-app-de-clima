package com.example.practica1.data

import com.example.practica1.data.remote.WeatherApiClient
import com.example.practica1.domain.WeatherInfo
import com.example.practica1.util.WeatherCodeMapper

class WeatherRepository {
    private val geocodingApi = WeatherApiClient.geocodingApi
    private val forecastApi = WeatherApiClient.forecastApi

    suspend fun getWeatherForCity(cityName: String): Result<WeatherInfo> = runCatching {
        val trimmed = cityName.trim()
        require(trimmed.isNotEmpty()) { "Escribe el nombre de una ciudad" }

        val location = geocodingApi.searchCity(trimmed).results?.firstOrNull()
            ?: throw IllegalArgumentException("No se encontró la ciudad \"$trimmed\"")

        val forecast = forecastApi.getForecast(location.latitude, location.longitude)
        val displayName = buildString {
            append(location.name)
            location.admin1?.let { append(", $it") }
            location.country?.let { append(" ($it)") }
        }

        WeatherInfo(
            locationName = displayName,
            condition = WeatherCodeMapper.toSpanishDescription(forecast.current.weatherCode),
            temperatureCelsius = forecast.current.temperature,
            humidityPercent = forecast.current.humidity
        )
    }
}
