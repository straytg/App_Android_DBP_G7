package com.example.dbp_app_tf.ui.screens

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.dbp_app_tf.ui.components.*
import com.example.dbp_app_tf.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen(onBackClick: () -> Unit, onLogout: () -> Unit) {
    val userName = "Juan Perez"
    val userEmail = "juan.perez@example.com"
    val userRole = "Paciente"
    val fechaRegistro = "15/03/2024"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Perfil", color = Color.White) },
                navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)
            )
        },
        containerColor = HCEBackground
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HCECard {
                    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                        // CORREGIDO: Usamos Person en lugar de AccountCircle
                        Icon(Icons.Filled.Person, null, tint = HCEPrimary, modifier = Modifier.size(80.dp))
                        Spacer(Modifier.height(8.dp))
                        Text(userName, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        HCEBadge(userRole, HCETextSecondary, HCEBackground)
                    }
                }
            }

            item {
                // CORREGIDO: Usamos Settings en lugar de ManageAccounts
                SectionCard("Datos de la Cuenta", Icons.Filled.Settings) {
                    HCEDetailItem("Usuario", "jperez")
                    HCEDetailItem("Email", userEmail)
                    HCEDetailItem("Fecha Registro", fechaRegistro, isLast = true)
                }
            }

            item {
                HCEButton("Cerrar Sesión", onClick = onLogout, icon = Icons.AutoMirrored.Filled.ExitToApp, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}