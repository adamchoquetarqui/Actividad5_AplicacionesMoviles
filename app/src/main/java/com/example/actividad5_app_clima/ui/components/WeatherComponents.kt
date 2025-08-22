package com.example.actividad5_app_clima.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.actividad5_app_clima.R
import com.example.actividad5_app_clima.data.WeatherResponse
import com.example.actividad5_app_clima.ui.theme.UpdsBlue
import com.example.actividad5_app_clima.ui.theme.UpdsGold
import com.example.actividad5_app_clima.ui.theme.UpdsLightBlue
import com.example.actividad5_app_clima.ui.theme.UpdsSlate
import com.example.actividad5_app_clima.ui.theme.UpdsGray
import com.example.actividad5_app_clima.ui.theme.UpdsLightGold
import com.example.actividad5_app_clima.ui.theme.UpdsWhite
import com.example.actividad5_app_clima.ui.theme.UpdsOffWhite
import com.example.actividad5_app_clima.ui.theme.TextPrimary
import com.example.actividad5_app_clima.ui.theme.TextSecondary
import com.example.actividad5_app_clima.ui.theme.TextTertiary
import com.example.actividad5_app_clima.utils.WeatherUtils

@Composable
fun UniversityHeader(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = UpdsBlue
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo de la UPDS
            Image(
                painter = painterResource(id = R.drawable.upds_logo),
                contentDescription = "Logo UPDS",
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Fit
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Nombre de la universidad
            Text(
                text = "Universidad Privada Domingo Savio",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Materia
            Text(
                text = "Aplicaciones Móviles I",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = UpdsLightBlue,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Nombre del estudiante
            Text(
                text = "Adam Fabio Choquetarqui Villca",
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = UpdsLightGold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun WeatherInfoCard(weatherData: WeatherResponse) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = UpdsWhite
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Información de la ubicación
            LocationInfo(weatherData.location)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Condición actual del clima
            CurrentWeatherInfo(weatherData.current)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Detalles adicionales
            WeatherDetails(weatherData.current)
        }
    }
}

@Composable
fun LocationInfo(location: com.example.actividad5_app_clima.data.Location) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = location.name,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = UpdsBlue
        )
        Text(
            text = "${location.region}, ${location.country}",
            fontSize = 16.sp,
            color = TextSecondary
        )
        Text(
            text = "Coordenadas: ${location.lat}, ${location.lon}",
            fontSize = 12.sp,
            color = TextTertiary
        )
    }
}

@Composable
fun CurrentWeatherInfo(current: com.example.actividad5_app_clima.data.Current) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = WeatherUtils.formatTemperature(current.tempC),
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = UpdsGold
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = WeatherUtils.getWeatherEmoji(current.condition.code),
                fontSize = 24.sp
            )
            Spacer(modifier = Modifier.width(8.dp))
                    Text(
            text = current.condition.text,
            fontSize = 18.sp,
            color = TextSecondary
        )
    }
    Text(
        text = "${stringResource(R.string.feels_like)} ${WeatherUtils.formatTemperature(current.feelslikeC)}",
        fontSize = 16.sp,
        color = TextTertiary
    )
    }
}

@Composable
fun WeatherDetails(current: com.example.actividad5_app_clima.data.Current) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        DetailRow(
            label = stringResource(R.string.humidity),
            value = "${current.humidity}%"
        )
        DetailRow(
            label = stringResource(R.string.wind_speed),
            value = WeatherUtils.formatWindSpeed(current.windKph)
        )
        DetailRow(
            label = stringResource(R.string.pressure),
            value = WeatherUtils.formatPressure(current.pressureMb)
        )
        DetailRow(
            label = stringResource(R.string.visibility),
            value = WeatherUtils.formatVisibility(current.visKm)
        )
        DetailRow(
            label = stringResource(R.string.uv_index),
            value = "${current.uv} (${WeatherUtils.getUvDescription(current.uv)})"
        )
        DetailRow(
            label = stringResource(R.string.last_updated),
            value = WeatherUtils.formatLastUpdated(current.lastUpdated)
        )
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = UpdsBlue
        )
        Text(
            text = value,
            fontSize = 14.sp,
            color = TextSecondary
        )
    }
}

@Composable
fun SearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = UpdsOffWhite
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                label = { Text(stringResource(R.string.search_hint)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = UpdsBlue,
                    unfocusedBorderColor = UpdsSlate,
                    focusedLabelColor = UpdsBlue,
                    unfocusedLabelColor = UpdsSlate,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary,
                    focusedContainerColor = UpdsWhite,
                    unfocusedContainerColor = UpdsWhite
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = onSearch,
                colors = ButtonDefaults.buttonColors(
                    containerColor = UpdsBlue
                )
            ) {
                Text(
                    text = stringResource(R.string.search_button),
                    color = UpdsWhite
                )
            }
        }
    }
}

@Composable
fun ErrorMessage(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "⚠️",
                fontSize = 48.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                color = MaterialTheme.colorScheme.onErrorContainer,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    containerColor = UpdsBlue
                )
            ) {
                Text(
                    text = stringResource(R.string.try_again),
                    color = UpdsWhite
                )
            }
        }
    }
}

@Composable
fun LoadingIndicator(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator(
                color = UpdsBlue
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Consultando el clima...",
                fontSize = 16.sp,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun InitialMessage(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🌤️",
                fontSize = 64.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.enter_city_name),
                fontSize = 18.sp,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
