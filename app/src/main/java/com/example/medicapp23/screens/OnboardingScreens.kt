package com.example.medicapp23.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen1(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                actions = {
                    TextButton(onClick = { navController.navigate("login") }) {
                        Text("Пропустить", color = Color(0xFF2F80ED))
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .scrollable(rememberScrollState(), Orientation.Vertical),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(Color(0xFF2F80ED), shape = MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Text("", fontSize = 60.sp)
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                "Анализы",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Text(
                "Экспресс сбор и получение проб",
                color = Color.Gray,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(32.dp))


            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF2F80ED), shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
            }
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.navigate("onboarding2") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2F80ED))
            ) {
                Text("Далее")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen2(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                actions = {
                    TextButton(onClick = { navController.navigate("login") }) {
                        Text("Пропустить", color = Color(0xFF2F80ED))
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .scrollable(rememberScrollState(), Orientation.Vertical),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(Color(0xFF27AE60), shape = MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Text("", fontSize = 60.sp)
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                "Уведомления",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Text(
                "Вы быстро узнаете о результатах",
                color = Color.Gray,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF2F80ED), shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navController.navigate("onboarding3") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2F80ED))
            ) {
                Text("Далее")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen3(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                actions = {
                    TextButton(onClick = { navController.navigate("login") }) {
                        Text("Пропустить", color = Color(0xFF2F80ED))
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .scrollable(rememberScrollState(), Orientation.Vertical),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .background(Color(0xFFF2994A), shape = MaterialTheme.shapes.medium),
                contentAlignment = Alignment.Center
            ) {
                Text("", fontSize = 60.sp)
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                "Мониторинг",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Text(
                "Наши врачи всегда наблюдают за вашими показателями здоровья",
                color = Color.Gray,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.LightGray, shape = MaterialTheme.shapes.medium)
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF2F80ED), shape = MaterialTheme.shapes.medium)
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navController.navigate("login") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2F80ED))
            ) {
                Text("Завершить")
            }
        }
    }
}