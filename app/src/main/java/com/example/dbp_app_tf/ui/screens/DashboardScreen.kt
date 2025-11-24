package com.example.dbp_app_tf.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dbp_app_tf.data.*
import com.example.dbp_app_tf.ui.components.*
import com.example.dbp_app_tf.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToPacientes: () -> Unit,
    onNavigateToCitas: () -> Unit,
    onCitaClick: (Int) -> Unit,
    onNavigateToPerfil: () -> Unit,      // <--- NUEVO
    onNavigateToCalendario: () -> Unit,  // <--- NUEVO
    onLogout: () -> Unit
) {
    val data = DashboardData(
        userName = "Juan Perez",
        userRole = "Paciente",
        totalPacientes = 150, totalCitas = 45, citasPendientes = 5, citasHoy = 3,
        citasConfirmadas = 12, historiasClinicas = 85, totalMedicos = 10,
        proximaCitaDestacada = Cita(1, 1, "Yo", "123", "Dr. House", "Mañana", "10:00", "10:30", "Chequeo", null, "Confirmada"),
        proximasCitas = listOf(
            Cita(1, 1, "Maria", "111", "Dr. House", "Hoy", "15:00", "15:30", "Consulta", null, "Pendiente"),
            Cita(2, 2, "Pepe", "222", "Dr. House", "Hoy", "16:00", "16:30", "Control", null, "Confirmada")
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Sistema HCE", color = Color.White, fontSize = 18.sp)
                        Text("Hola, ${data.userName}", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark),
                actions = { IconButton(onClick = onLogout) { Icon(Icons.AutoMirrored.Filled.ExitToApp, "Salir", tint = Color.White) } }
            )
        },
        containerColor = HCEBackground
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (data.userRole) {
                "Administrador" -> AdminDashboardContent(data, onNavigateToPacientes, onNavigateToCitas, onCitaClick, onNavigateToCalendario)
                "Medico" -> MedicoDashboardContent(data, onNavigateToCitas, onCitaClick)
                "Paciente" -> PacienteDashboardContent(data, onNavigateToCitas, onCitaClick, onNavigateToPerfil)
                else -> Text("Rol desconocido", modifier = Modifier.padding(16.dp))
            }
        }
    }
}

@Composable
fun AdminDashboardContent(
    data: DashboardData,
    toPacientes: () -> Unit,
    toCitas: () -> Unit,
    toDetalleCita: (Int) -> Unit,
    toCalendario: () -> Unit // <--- RECIBIDO
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { HCEPageHeader("Panel Administrativo", Icons.Filled.AdminPanelSettings) }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Box(Modifier.weight(1f)) { HCEStatCard("Pacientes", "${data.totalPacientes}", Icons.Filled.People, HCEPrimary) }
                    Box(Modifier.weight(1f)) { HCEStatCard("Citas Total", "${data.totalCitas}", Icons.Filled.DateRange, HCEInfo) }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Box(Modifier.weight(1f)) { HCEStatCard("Pendientes", "${data.citasPendientes}", Icons.Filled.Schedule, HCEWarning) }
                    Box(Modifier.weight(1f)) { HCEStatCard("Médicos", "${data.totalMedicos}", Icons.Filled.MedicalServices, Color(0xFF2DD4BF)) }
                }
            }
        }

        item {
            HCECard {
                Text("Tareas Administrativas", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(16.dp))
                TaskItem("Confirmar citas pendientes", "${data.citasPendientes}", HCEWarning, Icons.Filled.Schedule, onClick = toCitas)
                TaskItem("Gestionar pacientes", "${data.totalPacientes}", HCEPrimary, Icons.Filled.People, onClick = toPacientes)
                // Tarea nueva conectada
                TaskItem("Ver Calendario Global", "-", HCEInfo, Icons.Filled.DateRange, onClick = toCalendario)
            }
        }

        item {
            Text("Próximas Citas", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(bottom = 8.dp))
            if (data.proximasCitas.isEmpty()) {
                Text("No hay citas próximas.", color = HCETextSecondary)
            } else {
                data.proximasCitas.forEach { cita ->
                    CitaItemCard(cita, onClick = { toDetalleCita(cita.id) })
                    Spacer(Modifier.height(8.dp))
                }
                HCEButton("Ver Todas las Citas", onClick = toCitas, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
fun TaskItem(text: String, count: String, color: Color, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            Text(text, color = HCETextPrimary)
        }
        HCEBadge(count, Color.White, color)
    }
    HorizontalDivider(color = HCEBorder)
}

@Composable
fun MedicoDashboardContent(data: DashboardData, toCitas: () -> Unit, toDetalleCita: (Int) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { HCEPageHeader("Panel del Médico", Icons.Filled.MedicalServices) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(Modifier.weight(1f)) { HCEStatCard("Pendientes", "${data.citasPendientes}", Icons.Filled.Schedule, HCEWarning) }
                Box(Modifier.weight(1f)) { HCEStatCard("Hoy", "${data.citasHoy}", Icons.Filled.Today, HCESuccess) }
            }
        }
        item {
            SectionCard("Mis Próximas Citas", Icons.Filled.DateRange) {
                if (data.proximasCitas.isEmpty()) {
                    Text("No tiene citas próximas.", color = HCETextSecondary)
                } else {
                    data.proximasCitas.forEach { cita ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { toDetalleCita(cita.id) }
                                .padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(cita.pacienteNombre, fontWeight = FontWeight.Bold)
                                Text("${cita.fecha} ${cita.horaInicio}", fontSize = 12.sp, color = HCETextSecondary)
                            }
                            HCEBadge(cita.estado, HCEPrimary, Color(0xFFDBEAFE))
                        }
                        HorizontalDivider(color = HCEBorder)
                    }
                    Spacer(Modifier.height(12.dp))
                    HCEButton("Ver Agenda Completa", onClick = toCitas, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
fun PacienteDashboardContent(
    data: DashboardData,
    toCitas: () -> Unit,
    toDetalleCita: (Int) -> Unit,
    toPerfil: () -> Unit // <--- RECIBIDO
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { HCEPageHeader("Mi Panel Personal", Icons.Filled.Person) }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(Modifier.weight(1f).clickable { toCitas() }) {
                    HCEStatCard("Mis Citas", "${data.totalCitas}", Icons.Filled.DateRange, HCEPrimary)
                }
                Box(Modifier.weight(1f)) {
                    HCEStatCard("Historias", "${data.historiasClinicas}", Icons.Filled.History, Color(0xFFA78BFA))
                }
            }
        }

        item {
            if (data.proximaCitaDestacada != null) {
                val cita = data.proximaCitaDestacada!!
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { toDetalleCita(cita.id) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Brush.linearGradient(listOf(Color(0xFF06B6D4), Color(0xFF0891B2))))
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.EventAvailable, null, tint = Color.White)
                            Spacer(Modifier.width(8.dp))
                            Text("Tu Próxima Cita", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.DateRange, null, tint = HCEPrimary, modifier = Modifier.size(24.dp))
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(cita.fecha, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Text("${cita.horaInicio} - ${cita.horaFin}", color = HCETextPrimary)
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.MedicalServices, null, tint = HCEPrimary, modifier = Modifier.size(24.dp))
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text("Médico", fontSize = 12.sp, color = HCETextSecondary)
                                    Text(cita.medicoNombre, fontWeight = FontWeight.SemiBold)
                                }
                            }
                            Surface(
                                color = Color(0xFFFEF3C7),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Warning, null, tint = HCEWarning, modifier = Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Llegar 10 min antes", color = Color(0xFF92400E), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            } else {
                Surface(
                    color = Color(0xFFEFF6FF),
                    shape = RoundedCornerShape(8.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, HCEPrimary.copy(alpha=0.3f))
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Info, null, tint = HCEPrimary)
                        Spacer(Modifier.width(12.dp))
                        Text("No tienes citas programadas.", color = HCETextPrimary)
                    }
                }
            }
        }

        item {
            Text("Accesos Rápidos", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))
            HCECard {
                // CLICK CONECTADO A PERFIL
                QuickAccessItem("Ver Mi Perfil", "Información personal", Icons.Filled.Person, HCEPrimary, onClick = toPerfil)
                QuickAccessItem("Mis Citas / Historial", "Ver agenda médica", Icons.Filled.DateRange, HCESuccess, onClick = toCitas)
            }
        }
    }
}

@Composable
fun QuickAccessItem(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = color, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(16.dp))
        Column {
            Text(title, fontWeight = FontWeight.Bold, color = HCETextPrimary)
            Text(subtitle, fontSize = 12.sp, color = HCETextSecondary)
        }
        Spacer(Modifier.weight(1f))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = HCEBorder)
    }
    HorizontalDivider(color = HCEBorder.copy(alpha=0.5f))
}