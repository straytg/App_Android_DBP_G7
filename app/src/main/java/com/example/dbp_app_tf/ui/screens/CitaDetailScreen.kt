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
import com.example.dbp_app_tf.data.Cita
import com.example.dbp_app_tf.ui.components.*
import com.example.dbp_app_tf.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitaDetailScreen(citaId: Int, onBackClick: () -> Unit, onAtenderClick: (Int) -> Unit) {
    val cita = Cita(citaId, 1, "Juan Perez", "12345678", "Dr. House", "24/11/2025", "10:00", "10:30", "Dolor de cabeza persistente", "Requiere silla de ruedas", "Pendiente")
    Scaffold(
        topBar = { TopAppBar(title = { Text("Detalle de Cita", color = Color.White) }, navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)) },
        containerColor = HCEBackground
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { SectionCard(title = "Información de la Cita", icon = Icons.Filled.Info) { HCEDetailItem("Fecha", "${cita.fecha} | ${cita.horaInicio} - ${cita.horaFin}", { Icon(Icons.Filled.Event, null, tint = HCEPrimary) }); HCEDetailItem("Paciente", cita.pacienteNombre, { Icon(Icons.Filled.Person, null, tint = HCEPrimary) }); HCEDetailItem("Médico", cita.medicoNombre, { Icon(Icons.Filled.MedicalServices, null, tint = HCEPrimary) }); HCEDetailItem("Motivo", cita.motivo); HCEDetailItem("Estado", cita.estado, isLast = true) } }
            if (cita.estado != "Cancelada" && cita.estado != "Atendida") { item { HCECard { Text("Acciones Disponibles", style = MaterialTheme.typography.titleMedium, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold); Spacer(modifier = Modifier.height(16.dp)); if (cita.estado == "Pendiente") { Button(onClick = { }, colors = ButtonDefaults.buttonColors(containerColor = HCEInfo), modifier = Modifier.fillMaxWidth().height(48.dp), shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)) { Icon(Icons.Filled.Check, null); Spacer(Modifier.width(8.dp)); Text("Confirmar Cita") }; Spacer(Modifier.height(12.dp)) }; Button(onClick = { onAtenderClick(cita.id) }, colors = ButtonDefaults.buttonColors(containerColor = HCESuccess), modifier = Modifier.fillMaxWidth().height(48.dp), shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)) { Icon(Icons.Filled.MedicalServices, null); Spacer(Modifier.width(8.dp)); Text("Marcar como Atendida") }; Spacer(Modifier.height(12.dp)); Button(onClick = { }, colors = ButtonDefaults.buttonColors(containerColor = HCEDanger), modifier = Modifier.fillMaxWidth().height(48.dp), shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)) { Icon(Icons.Filled.Close, null); Spacer(Modifier.width(8.dp)); Text("Cancelar Cita") } } } }
        }
    }
}