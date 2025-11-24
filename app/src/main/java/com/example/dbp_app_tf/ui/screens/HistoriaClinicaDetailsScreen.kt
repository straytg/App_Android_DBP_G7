package com.example.dbp_app_tf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.dbp_app_tf.data.HistoriaClinica
import com.example.dbp_app_tf.ui.components.*
import com.example.dbp_app_tf.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoriaClinicaDetailsScreen(historiaId: Int, onBackClick: () -> Unit) {
    val historia = HistoriaClinica(historiaId, 1, "Juan Perez", "12345678", "Dr. House", "24/11/2025", "24/11/2025 10:00", "Dolor", "Gastritis", "120/80", "37.5", "75.0", "1.75", "Omeprazol", "Dieta blanda")
    Scaffold(
        topBar = { TopAppBar(title = { Text("Historia #${historia.id}", color = Color.White) }, navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)) },
        containerColor = HCEBackground
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { SectionCard(title = "Consulta", icon = Icons.Filled.Info) { HCEDetailItem("Motivo", historia.motivoConsulta); HCEDetailItem("Diagnóstico", historia.diagnostico, isLast = true) } }
            item { SectionCard(title = "Signos Vitales", icon = Icons.Filled.Favorite) { HCEDetailItem("Presión", historia.presionArterial ?: "N/A"); HCEDetailItem("Temperatura", "${historia.temperatura} °C"); HCEDetailItem("Peso", "${historia.peso} kg", isLast = true) } }
            item { SectionCard(title = "Tratamiento", icon = Icons.Filled.Medication) { HCEDetailItem("Receta", historia.tratamiento, isLast = true) } }
        }
    }
}