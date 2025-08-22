# Instrucciones de Uso - App Clima

## Instalación

### Requisitos previos
- Android Studio (versión recomendada: Android Studio Hedgehog o superior)
- Dispositivo Android con API 26 (Android 8.0 Oreo) o superior
- Conexión a internet

### Pasos de instalación

1. **Descargar el proyecto**
   - Clona o descarga este proyecto en tu computadora
   - Abre Android Studio

2. **Abrir el proyecto**
   - En Android Studio, selecciona "Open an existing project"
   - Navega a la carpeta `Actividad5_app_clima` y selecciónala
   - Espera a que Android Studio sincronice el proyecto

3. **Configurar el dispositivo**
   - Conecta tu dispositivo Android a la computadora, o
   - Crea un emulador en Android Studio (AVD Manager)

4. **Ejecutar la aplicación**
   - Presiona el botón verde "Run" (▶️) en la barra de herramientas
   - Selecciona tu dispositivo o emulador
   - Espera a que la aplicación se instale y se ejecute

## Uso de la aplicación

### Pantalla principal
La aplicación se abre mostrando:
- Una barra superior con el título "App Clima"
- Un campo de texto para ingresar el nombre de la ciudad
- Un botón "Buscar" para consultar el clima

### Cómo buscar el clima de una ciudad

1. **Ingresa el nombre de la ciudad**
   - Escribe el nombre de la ciudad en el campo de texto
   - Puedes usar nombres en español o inglés
   - Ejemplos: "Madrid", "Barcelona", "New York", "Londres"

2. **Presiona el botón "Buscar"**
   - La aplicación mostrará un indicador de carga
   - Se conectará a la API de clima para obtener la información

3. **Visualiza la información**
   - **Ubicación**: Nombre de la ciudad, región y país
   - **Clima actual**: Temperatura, emoji del clima y descripción
   - **Sensación térmica**: Cómo se siente la temperatura
   - **Detalles**: Humedad, viento, presión, visibilidad e índice UV
   - **Última actualización**: Cuándo se actualizaron los datos

### Información mostrada

#### Temperatura
- Se muestra en grados Celsius (°C)
- Incluye la sensación térmica (cómo se siente realmente)

#### Condición del clima
- Descripción textual del clima actual
- Emoji representativo del tipo de clima

#### Detalles meteorológicos
- **Humedad**: Porcentaje de humedad en el aire
- **Velocidad del viento**: En kilómetros por hora
- **Presión**: Presión atmosférica en milibares
- **Visibilidad**: Distancia visible en kilómetros
- **Índice UV**: Nivel de radiación ultravioleta con descripción


## Consejos de uso

### Para mejores resultados
- Usa nombres de ciudades completos y correctos
- Espera a que termine la búsqueda antes de hacer otra
- Verifica tu conexión a internet antes de usar la app

### Ciudades recomendadas para probar
- **España**: Madrid, Barcelona, Valencia, Sevilla
- **América**: New York, Los Angeles, México DF, Buenos Aires
- **Europa**: Londres, París, Roma, Berlín
- **Asia**: Tokio, Beijing, Mumbai, Singapur

## Solución de problemas

### La aplicación no se instala
- Verifica que tu dispositivo tenga Android 8.0 o superior
- Asegúrate de tener suficiente espacio de almacenamiento
- Habilita la instalación de aplicaciones de fuentes desconocidas

### La aplicación se cierra inesperadamente
- Reinicia la aplicación
- Verifica que tengas una conexión estable a internet
- Limpia la caché de la aplicación en Configuración > Aplicaciones

### No se muestra información del clima
- Verifica tu conexión a internet
- Asegúrate de que el nombre de la ciudad sea correcto
- Intenta con una ciudad diferente para verificar

## Características técnicas

### Compatibilidad
- **Versión mínima de Android**: API 26 (Android 8.0 Oreo)
- **Versión objetivo**: API 36 (Android 14)
- **Arquitectura**: ARM64, x86_64

### Permisos requeridos
- **Internet**: Para conectarse a la API de clima
- **Estado de la red**: Para verificar la conectividad

### Almacenamiento
- **Tamaño de la aplicación**: Aproximadamente 15-20 MB
- **Datos en caché**: Se almacenan temporalmente para mejorar el rendimiento

## Soporte

Si encuentras algún problema o tienes preguntas:
1. Verifica que estés usando la versión más reciente de la aplicación
2. Revisa que tu dispositivo cumpla con los requisitos mínimos
3. Asegúrate de tener una conexión estable a internet
4. Contacta al desarrollador con detalles del problema

## Actualizaciones

La aplicación se actualiza automáticamente cuando:
- Se conecta a la API de clima
- Se obtienen nuevos datos meteorológicos
- Se actualiza la información de la ciudad buscada

---

**¡Disfruta usando App Clima para conocer el tiempo en cualquier parte del mundo!** 🌍☀️🌧️
