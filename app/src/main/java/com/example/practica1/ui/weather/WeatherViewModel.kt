package com.example.practica1.ui.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practica1.data.WeatherRepository
import com.example.practica1.domain.WeatherInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class WeatherUiState(
    val cityInput: String = "",
    val isLoading: Boolean = false,
    val weather: WeatherInfo? = null,
    val errorMessage: String? = null
)

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun onCityChange(value: String) {
        _uiState.update { it.copy(cityInput = value, errorMessage = null) }
    }

    fun searchWeather() {
        val city = _uiState.value.cityInput
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            repository.getWeatherForCity(city)
                .onSuccess { weather ->
                    _uiState.update {
                        it.copy(isLoading = false, weather = weather, errorMessage = null)
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Error al obtener el clima"
                        )
                    }
                }
        }
    }
}
