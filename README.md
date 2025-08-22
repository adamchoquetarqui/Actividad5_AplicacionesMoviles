# Aplicación de Clima - UPDS

![Icono](icono.jpg) ![Pantalla Principal](pantalla_principal.jpg) ![Busqueda](resultado1.jpg) ![Resultado](resultado2.jpg)

## Descripción
Esta es una aplicación móvil desarrollada para la materia **Aplicaciones Móviles I** de la **Universidad Privada Domingo Savio**.

## Información del Proyecto
- **Universidad**: Universidad Privada Domingo Savio
- **Materia**: Aplicaciones Móviles I
- **Estudiante**: Adam Fabio Choquetarqui Villca
- **Tecnologías**: Kotlin, Jetpack Compose, Material Design 3

## Características de la Aplicación

### 🎨 Paleta de Colores
La aplicación utiliza una paleta de colores personalizada basada en el logo de la UPDS:
- **Azul Institucional**: Color principal de la universidad
- **Dorado Institucional**: Color secundario para destacar elementos importantes
- **Colores Complementarios**: Tonos de gris y azul para una interfaz elegante

### 🏛️ Header Institucional
- Logo oficial de la UPDS
- Nombre completo de la universidad
- Materia y nombre del estudiante
- Diseño elegante con colores institucionales

### 🌤️ Funcionalidades del Clima
- Búsqueda de ciudades por nombre
- Información detallada del clima actual
- Temperatura, humedad, velocidad del viento
- Presión atmosférica, visibilidad y índice UV
- Interfaz moderna y responsiva

## Estructura del Proyecto

```
app/src/main/java/com/example/actividad5_app_clima/
├── api/                    # API del clima
├── config/                 # Configuración de la aplicación
├── data/                   # Modelos de datos
├── repository/             # Repositorio de datos
├── ui/                     # Interfaz de usuario
│   ├── components/         # Componentes reutilizables
│   ├── screens/           # Pantallas de la aplicación
│   └── theme/             # Tema y colores
├── utils/                  # Utilidades
├── viewmodel/             # ViewModels
└── MainActivity.kt        # Actividad principal
```

## Tecnologías Utilizadas

- **Kotlin**: Lenguaje de programación principal
- **Jetpack Compose**: Framework de UI moderna
- **Material Design 3**: Sistema de diseño
- **MVVM**: Arquitectura de la aplicación
- **Retrofit**: Cliente HTTP para APIs
- **Coroutines**: Programación asíncrona

## Manejo de errores

### Ciudad no encontrada
- **Síntoma**: Mensaje "Ciudad no encontrada. Verifica el nombre e intenta de nuevo."
- **Solución**: 
  - Verifica la ortografía del nombre de la ciudad
  - Intenta usar el nombre en el idioma local
  - Usa nombres más específicos (ej: "Barcelona, Spain")

### Error de conexión
- **Síntoma**: Mensaje "Error de conexión. Verifica tu conexión a internet."
- **Solución**:
  - Verifica tu conexión a internet
  - Asegúrate de que el dispositivo tenga acceso a la red
  - Intenta nuevamente

### Error de API
- **Síntoma**: Mensaje "Error de autenticación. Verifica la API key."
- **Solución**:
  - La API key ya está configurada en el proyecto
  - Si persiste el error, contacta al desarrollador

### Otros errores
- **Síntoma**: Mensajes de error genéricos
- **Solución**: Presiona "Intentar de nuevo" o reinicia la aplicación

## Capturas de Pantalla



La aplicación incluye:
- Header institucional con logo de la UPDS
- Interfaz de búsqueda elegante
- Tarjetas de información del clima con colores institucionales
- Diseño responsivo y accesible

## Colores de la UPDS

- **Azul Principal**: #1E3A8A
- **Azul Claro**: #3B82F6
- **Azul Oscuro**: #1E40AF
- **Dorado**: #D97706
- **Dorado Claro**: #F59E0B
- **Dorado Oscuro**: #B45309

## Contribuciones

Este proyecto fue desarrollado como parte de la actividad académica de la UPDS.

## Licencia

Proyecto académico de la Universidad Privada Domingo Savio.
