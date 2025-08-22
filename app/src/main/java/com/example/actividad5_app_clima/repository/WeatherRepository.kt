package com.example.actividad5_app_clima.repository

import com.example.actividad5_app_clima.api.WeatherApi
import com.example.actividad5_app_clima.config.ApiConfig
import com.example.actividad5_app_clima.data.WeatherResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class WeatherRepository {
    private val weatherApi: WeatherApi by lazy {
        Retrofit.Builder()
            .baseUrl(ApiConfig.WEATHER_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApi::class.java)
    }

    suspend fun getWeatherData(city: String): Result<WeatherResponse> = withContext(Dispatchers.IO) {
        try {
            val response = weatherApi.getCurrentWeather(
                apiKey = ApiConfig.WEATHER_API_KEY,
                city = city
            )
            
            if (response.error != null) {
                Result.failure(Exception(response.error.message))
            } else {
                Result.success(response)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
