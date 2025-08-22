package com.example.actividad5_app_clima.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.actividad5_app_clima.config.AppConstants
import com.example.actividad5_app_clima.data.WeatherResponse
import com.example.actividad5_app_clima.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class WeatherUiState {
    object Initial : WeatherUiState()
    object Loading : WeatherUiState()
    data class Success(val weatherData: WeatherResponse) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}

class WeatherViewModel : ViewModel() {
    private val repository = WeatherRepository()
    
    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Initial)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()
    
    fun searchWeather(city: String) {
        val trimmedCity = city.trim()
        
        if (trimmedCity.isBlank()) {
            _uiState.value = WeatherUiState.Error("Por favor ingresa el nombre de una ciudad")
            return
        }
        
        if (trimmedCity.length < AppConstants.MIN_CITY_NAME_LENGTH) {
            _uiState.value = WeatherUiState.Error("El nombre de la ciudad debe tener al menos ${AppConstants.MIN_CITY_NAME_LENGTH} caracteres")
            return
        }
        
        if (trimmedCity.length > AppConstants.MAX_CITY_NAME_LENGTH) {
            _uiState.value = WeatherUiState.Error("El nombre de la ciudad es demasiado largo")
            return
        }
        
        _uiState.value = WeatherUiState.Loading
        
        viewModelScope.launch {
            repository.getWeatherData(trimmedCity).fold(
                onSuccess = { weatherData ->
                    _uiState.value = WeatherUiState.Success(weatherData)
                },
                onFailure = { exception ->
                    val errorMessage = when {
                        exception.message?.contains("No matching location found") == true -> 
                            "Ciudad no encontrada. Verifica el nombre e intenta de nuevo."
                        exception.message?.contains("API key") == true -> 
                            "Error de autenticación. Verifica la API key."
                        exception.message?.contains("timeout") == true -> 
                            AppConstants.ERROR_NETWORK
                        exception.message?.contains("rate limit") == true -> 
                            AppConstants.ERROR_API_LIMIT
                        exception.message?.contains("server") == true -> 
                            AppConstants.ERROR_SERVER
                        else -> AppConstants.ERROR_UNKNOWN
                    }
                    _uiState.value = WeatherUiState.Error(errorMessage)
                }
            )
        }
    }
    
    fun resetState() {
        _uiState.value = WeatherUiState.Initial
    }
}
