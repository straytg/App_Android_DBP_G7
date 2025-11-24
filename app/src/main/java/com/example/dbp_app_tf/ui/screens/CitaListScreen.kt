package com.example.dbp_app_tf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset // Importante para que funcione el efecto
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dbp_app_tf.data.Cita
import com.example.dbp_app_tf.ui.components.*
import com.example.dbp_app_tf.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitaListScreen(
    onCitaPendienteClick: (Int) -> Unit,
    onHistoriaClick: (Int) -> Unit,
    onBackClick: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    // Mock Data
    val citasPendientes = listOf(
        Cita(1, 1, "Juan Perez", "12345678", "Dr. House", "24/11/2025", "10:00", "10:30", "Dolor de cabeza", null, "Pendiente"),
        Cita(3, 3, "Carlos Diaz", "11223344", "Dr. House", "25/11/2025", "09:00", "09:30", "Control Cardiólogo", null, "Confirmada")
    )
    val citasAtendidas = listOf(
        Cita(2, 2, "Maria Lopez", "87654321", "Dra. Grey", "20/11/2025", "15:00", "15:30", "Chequeo General", "Todo ok", "Atendida"),
        Cita(4, 4, "Ana Lima", "99887766", "Dra. Grey", "19/11/2025", "11:00", "11:30", "Gripe", "Cancelada por paciente", "Cancelada")
    )

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = { Text("Gestión de Citas", color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)
                )

                // --- CORRECCIÓN AQUÍ ---
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = HCEPrimaryDark,
                    contentColor = Color.White,
                    indicator = { tabPositions -> // Le damos nombre explícito "tabPositions"
                        if (selectedTab < tabPositions.size) {
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                                color = HCEWarning
                            )
                        }
                    }
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Programadas", fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Historial", fontWeight = FontWeight.Bold) }
                    )
                }
            }
        },
        containerColor = HCEBackground
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val listaMostrar = if (selectedTab == 0) citasPendientes else citasAtendidas

            if (listaMostrar.isEmpty()) {
                item {
                    Text("No hay citas en esta sección.", modifier = Modifier.padding(16.dp), color = HCETextSecondary)
                }
            } else {
                items(listaMostrar) { cita ->
                    CitaItemCard(
                        cita = cita,
                        onClick = {
                            if (selectedTab == 0) onCitaPendienteClick(cita.id)
                            else onHistoriaClick(cita.id)
                        }
                    )
                }
            }
        }
    }
}