package com.example.actividad5_app_clima.config

object AppConstants {
    // Configuración de la API
    const val API_TIMEOUT_SECONDS = 30L
    const val MAX_CITY_NAME_LENGTH = 100
    
    // Configuración de la UI
    const val ANIMATION_DURATION = 300L
    const val CARD_ELEVATION = 8
    const val SPACING_SMALL = 8
    const val SPACING_MEDIUM = 16
    const val SPACING_LARGE = 24
    
    // Mensajes de error
    const val ERROR_NETWORK = "Error de conexión. Verifica tu conexión a internet."
    const val ERROR_API_LIMIT = "Límite de API alcanzado. Intenta más tarde."
    const val ERROR_SERVER = "Error del servidor. Intenta más tarde."
    const val ERROR_UNKNOWN = "Error desconocido. Intenta nuevamente."
    
    // Configuración de formato
    const val DATE_FORMAT_INPUT = "yyyy-MM-dd HH:mm"
    const val DATE_FORMAT_OUTPUT = "dd/MM/yyyy HH:mm"
    const val LOCALE_SPANISH = "es"
    
    // Configuración de validación
    const val MIN_CITY_NAME_LENGTH = 2
    const val ALLOWED_CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZáéíóúÁÉÍÓÚñÑ -"
}
