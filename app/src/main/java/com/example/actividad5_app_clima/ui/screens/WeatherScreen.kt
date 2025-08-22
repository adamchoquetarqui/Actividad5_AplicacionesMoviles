package com.example.actividad5_app_clima.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.actividad5_app_clima.R
import com.example.actividad5_app_clima.ui.components.*
import com.example.actividad5_app_clima.ui.theme.UpdsBlue
import com.example.actividad5_app_clima.viewmodel.WeatherUiState
import com.example.actividad5_app_clima.viewmodel.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    modifier: Modifier = Modifier,
    viewModel: WeatherViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = stringResource(R.string.app_name),
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    ) 
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = UpdsBlue,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header de la universidad
            UniversityHeader()
            
            // Barra de búsqueda
            SearchBar(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                onSearch = {
                    viewModel.searchWeather(searchQuery.trim())
                }
            )
            
            // Contenido principal
            when (val currentState = uiState) {
                is WeatherUiState.Initial -> {
                    InitialMessage()
                }
                is WeatherUiState.Loading -> {
                    LoadingIndicator()
                }
                is WeatherUiState.Success -> {
                    WeatherInfoCard(currentState.weatherData)
                }
                is WeatherUiState.Error -> {
                    ErrorMessage(
                        message = currentState.message,
                        onRetry = {
                            if (searchQuery.isNotBlank()) {
                                viewModel.searchWeather(searchQuery.trim())
                            }
                        }
                    )
                }
            }
        }
    }
}
