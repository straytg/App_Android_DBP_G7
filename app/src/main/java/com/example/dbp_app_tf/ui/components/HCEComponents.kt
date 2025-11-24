package com.example.dbp_app_tf.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dbp_app_tf.data.Cita
import com.example.dbp_app_tf.ui.theme.*

@Composable
fun HCECard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = HCESurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) { Column(modifier = Modifier.padding(24.dp)) { content() } }
}

@Composable
fun HCEPageHeader(title: String, icon: ImageVector? = null) {
    Column(modifier = Modifier.padding(bottom = 24.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (icon != null) {
                Icon(icon, null, tint = HCEPrimary, modifier = Modifier.size(28.dp))
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = HCETextPrimary)
        }
        HorizontalDivider(modifier = Modifier.padding(top = 16.dp), color = HCEBorder, thickness = 2.dp)
    }
}

@Composable
fun HCEButton(text: String, onClick: () -> Unit, icon: ImageVector? = null, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick, modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues()
    ) {
        Box(
            modifier = Modifier.fillMaxSize().background(Brush.linearGradient(listOf(HCEPrimary, HCEPrimaryDark))),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) { Icon(icon, null, tint = Color.White); Spacer(modifier = Modifier.width(8.dp)) }
                Text(text, color = Color.White, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun HCEBadge(text: String, color: Color, containerColor: Color) {
    Surface(color = containerColor, shape = MaterialTheme.shapes.small, modifier = Modifier.padding(start = 8.dp)) {
        Text(text, color = color, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
    }
}

@Composable
fun HCEStatCard(title: String, value: String, icon: ImageVector, iconColor: Color) {
    HCECard(modifier = Modifier.padding(bottom = 16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Column {
                Text(value, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = HCETextPrimary)
                Text(title, fontSize = 14.sp, color = HCETextSecondary)
            }
            Box(modifier = Modifier.size(60.dp).background(iconColor.copy(alpha = 0.1f), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = iconColor, modifier = Modifier.size(30.dp))
            }
        }
    }
}

@Composable
fun CitaItemCard(cita: Cita, onClick: () -> Unit) {
    HCECard(modifier = Modifier.padding(0.dp)) {
        Column {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(cita.fecha, fontWeight = FontWeight.Bold, color = HCETextPrimary)
                    Text("${cita.horaInicio} - ${cita.horaFin}", fontSize = 12.sp, color = HCETextSecondary)
                }
                val (color, bg) = when(cita.estado) {
                    "Pendiente" -> HCEWarning to Color(0xFFFEF3C7)
                    "Confirmada" -> HCEPrimary to Color(0xFFDBEAFE)
                    "Atendida" -> HCESuccess to Color(0xFFDCFCE7)
                    else -> HCEDanger to Color(0xFFFEE2E2)
                }
                HCEBadge(cita.estado, color, bg)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Person, null, modifier = Modifier.size(16.dp), tint = HCESecondary)
                Spacer(modifier = Modifier.width(4.dp))
                Text("P: ${cita.pacienteNombre}", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.MedicalServices, null, modifier = Modifier.size(16.dp), tint = HCESecondary)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Dr: ${cita.medicoNombre}", style = MaterialTheme.typography.bodyMedium, fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            val btnText = if (cita.estado == "Atendida") "Ver Historia" else "Gestionar"
            HCEButton(btnText, onClick = onClick, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
fun SectionCard(title: String, icon: ImageVector, content: @Composable ColumnScope.() -> Unit) {
    HCECard(modifier = Modifier.padding(0.dp)) {
        Column {
            Row(modifier = Modifier.fillMaxWidth().background(Color(0xFFF1F5F9)).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = HCEPrimary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = HCETextPrimary)
            }
            HorizontalDivider(color = HCEBorder)
            Column(modifier = Modifier.padding(16.dp)) { content() }
        }
    }
}