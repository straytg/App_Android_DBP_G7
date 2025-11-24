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
import com.example.dbp_app_tf.data.Paciente
import com.example.dbp_app_tf.ui.components.*
import com.example.dbp_app_tf.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PacienteDetailScreen(pacienteId: Int, onBackClick: () -> Unit, onEditClick: (Int) -> Unit, onNuevaHistoriaClick: (Int) -> Unit) {
    val paciente = Paciente(pacienteId, "12345678", "Juan Carlos", "Pérez García", 30, "999888777", "Masculino")
    val alergias = "Penicilina"
    Scaffold(
        topBar = { TopAppBar(title = { Text("Detalle Paciente", color = Color.White) }, navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) } }, actions = { IconButton(onClick = { onEditClick(pacienteId) }) { Icon(Icons.Filled.Edit, null, tint = Color.White) } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)) },
        containerColor = HCEBackground
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { SectionCard("Información Personal", Icons.Filled.Person) { HCEDetailItem("DNI", paciente.dni, { Icon(Icons.Filled.Badge, null, tint = HCEPrimary) }); HCEDetailItem("Nombre", "${paciente.nombres} ${paciente.apellidos}"); HCEDetailItem("Edad", "${paciente.edad} años"); HCEDetailItem("Sexo", paciente.sexo, isLast = true) } }
            item { SectionCard("Información Médica", Icons.Filled.MedicalServices) { Row(modifier = Modifier.padding(vertical = 8.dp)) { Icon(Icons.Filled.Warning, null, tint = HCEWarning); Spacer(modifier = Modifier.width(8.dp)); Column { Text("Alergias", style = MaterialTheme.typography.titleSmall, color = HCETextSecondary); Text(alergias, style = MaterialTheme.typography.bodyMedium, color = HCEDanger) } } } }
            item { HCEButton("Nueva Historia Clínica", onClick = { onNuevaHistoriaClick(pacienteId) }, icon = Icons.Filled.PostAdd, modifier = Modifier.fillMaxWidth()) }
        }
    }
}