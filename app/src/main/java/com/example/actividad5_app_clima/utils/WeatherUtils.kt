package com.example.actividad5_app_clima.utils

import java.text.SimpleDateFormat
import java.util.*

object WeatherUtils {
    
    /**
     * Formatea la fecha y hora de la última actualización
     */
    fun formatLastUpdated(dateString: String): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
            val outputFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            val date = inputFormat.parse(dateString)
            date?.let { outputFormat.format(it) } ?: dateString
        } catch (e: Exception) {
            dateString
        }
    }
    
    /**
     * Obtiene el emoji del clima basado en el código de condición
     */
    fun getWeatherEmoji(conditionCode: Int): String {
        return when (conditionCode) {
            1000 -> "☀️" // Clear
            1003 -> "⛅" // Partly cloudy
            1006 -> "☁️" // Cloudy
            1009 -> "☁️" // Overcast
            1030 -> "🌫️" // Mist
            1063, 1150, 1153, 1180, 1183, 1186, 1189, 1192, 1195 -> "🌧️" // Rain
            1066, 1210, 1213, 1216, 1219, 1222, 1225, 1255, 1258 -> "❄️" // Snow
            1069, 1204, 1207, 1249, 1252 -> "🌨️" // Sleet
            1087 -> "⛈️" // Thundery outbreaks
            1114, 1117 -> "🌨️" // Blizzard
            1135, 1147 -> "🌫️" // Fog
            1273, 1276 -> "⛈️" // Patchy light rain with thunder
            1282 -> "⛈️" // Moderate or heavy rain with thunder
            1279, 1282 -> "⛈️" // Patchy light snow with thunder
            else -> "🌤️" // Default
        }
    }
    
    /**
     * Formatea la temperatura con el símbolo de grados
     */
    fun formatTemperature(temp: Double): String {
        return "${temp.toInt()}°C"
    }
    
    /**
     * Formatea la velocidad del viento
     */
    fun formatWindSpeed(speed: Double): String {
        return "${speed.toInt()} km/h"
    }
    
    /**
     * Formatea la presión atmosférica
     */
    fun formatPressure(pressure: Double): String {
        return "${pressure.toInt()} mb"
    }
    
    /**
     * Formatea la visibilidad
     */
    fun formatVisibility(visibility: Double): String {
        return "${visibility.toInt()} km"
    }
    
    /**
     * Obtiene la descripción del índice UV
     */
    fun getUvDescription(uv: Double): String {
        return when {
            uv <= 2 -> "Bajo"
            uv <= 5 -> "Moderado"
            uv <= 7 -> "Alto"
            uv <= 10 -> "Muy alto"
            else -> "Extremo"
        }
    }
}
