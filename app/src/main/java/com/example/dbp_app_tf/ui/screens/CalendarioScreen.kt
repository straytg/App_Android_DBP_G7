package com.example.dbp_app_tf.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.dbp_app_tf.data.Cita
import com.example.dbp_app_tf.ui.components.*
import com.example.dbp_app_tf.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarioScreen(onBackClick: () -> Unit, onCitaClick: (Int) -> Unit) {
    val dateState = rememberDatePickerState()
    // Formato para comparar fechas (Mismo formato que tus datos Mock: dd/MM/yyyy)
    val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    // Citas Mock
    val todasLasCitas = listOf(
        Cita(1, 1, "Juan Perez", "123", "Dr. House", "24/11/2025", "10:00", "10:30", "Dolor", null, "Pendiente"),
        Cita(2, 2, "Maria Lopez", "456", "Dra. Grey", "24/11/2025", "15:00", "15:30", "Control", null, "Confirmada"),
        Cita(3, 3, "Pepe", "789", "Dr. House", "25/11/2025", "09:00", "09:30", "Chequeo", null, "Pendiente")
    )

    // Filtramos las citas según la fecha seleccionada en el calendario
    val selectedDateMillis = dateState.selectedDateMillis
    val selectedDateString = if (selectedDateMillis != null) {
        formatter.format(Date(selectedDateMillis))
    } else {
        "" // O la fecha de hoy por defecto
    }

    val citasFiltradas = if (selectedDateString.isNotEmpty()) {
        todasLasCitas.filter { it.fecha == selectedDateString }
    } else {
        emptyList()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calendario de Citas", color = Color.White) },
                navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)
            )
        },
        containerColor = HCEBackground
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Calendario Visual
            DatePicker(
                state = dateState,
                modifier = Modifier.background(Color.White),
                colors = DatePickerDefaults.colors(selectedDayContainerColor = HCEPrimary)
            )

            HorizontalDivider(thickness = 2.dp, color = HCEBorder)

            // Lista de Citas del día seleccionado
            LazyColumn(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = if (selectedDateString.isEmpty()) "Selecciona una fecha" else "Citas del $selectedDateString",
                        style = MaterialTheme.typography.titleMedium,
                        color = HCETextPrimary
                    )
                }

                if (citasFiltradas.isEmpty() && selectedDateString.isNotEmpty()) {
                    item { Text("No hay citas programadas para este día.", color = HCETextSecondary) }
                } else {
                    items(citasFiltradas) { cita ->
                        CitaItemCard(cita = cita, onClick = { onCitaClick(cita.id) })
                    }
                }
            }
        }
    }
}