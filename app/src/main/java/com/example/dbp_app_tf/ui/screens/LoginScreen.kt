package com.example.dbp_app_tf.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.dbp_app_tf.data.LoginUiState
import com.example.dbp_app_tf.ui.theme.*

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onRegisterClick: () -> Unit // Necesario para AppNavigation
) {
    var uiState by remember { mutableStateOf(LoginUiState()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(HCEPrimaryDark, HCEPrimary))),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(0.9f),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Filled.LocalHospital, null, tint = HCEPrimary, modifier = Modifier.size(50.dp))
                Text("Sistema HCE", style = MaterialTheme.typography.headlineMedium, color = HCEPrimary)
                Text("Hospital PNP Luis N. Sáenz", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)

                Spacer(Modifier.height(32.dp))

                OutlinedTextField(
                    value = uiState.username,
                    onValueChange = { uiState = uiState.copy(username = it) },
                    label = { Text("Usuario") },
                    leadingIcon = { Icon(Icons.Filled.Person, null) },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = uiState.password,
                    onValueChange = { uiState = uiState.copy(password = it) },
                    label = { Text("Contraseña") },
                    leadingIcon = { Icon(Icons.Filled.Lock, null) },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = onLoginSuccess,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = HCEPrimary)
                ) {
                    Text("Iniciar Sesión")
                }

                Spacer(Modifier.height(16.dp))
                TextButton(onClick = onRegisterClick, modifier = Modifier.fillMaxWidth()) {
                    Text("¿No tienes cuenta? Regístrate aquí")
                }
            }
        }
    }
}