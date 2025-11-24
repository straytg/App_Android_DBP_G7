package com.example.dbp_app_tf.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dbp_app_tf.ui.components.*
import com.example.dbp_app_tf.ui.theme.*

data class UsuarioAdmin(val id: Int, val username: String, val rol: String, val activo: Boolean)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserManagementScreen(onBackClick: () -> Unit) {
    val usuarios = listOf(UsuarioAdmin(1, "admin", "Administrador", true), UsuarioAdmin(2, "medico1", "Medico", true), UsuarioAdmin(3, "paciente1", "Paciente", false))
    Scaffold(
        topBar = { TopAppBar(title = { Text("Gestión Usuarios", color = Color.White) }, navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)) },
        containerColor = HCEBackground
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(usuarios) { user ->
                HCECard(modifier = Modifier.padding(0.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { Column { Text(user.username, fontWeight = FontWeight.Bold, color = HCETextPrimary); Text(user.rol, style = MaterialTheme.typography.bodyMedium, color = HCETextSecondary) }; HCEBadge(if (user.activo) "Activo" else "Inactivo", if (user.activo) HCESuccess else HCEDanger, if (user.activo) Color(0xFFDCFCE7) else Color(0xFFFEE2E2)) }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { Button(onClick = {}, modifier = Modifier.weight(1f).height(36.dp), colors = ButtonDefaults.buttonColors(containerColor = HCEPrimary), contentPadding = PaddingValues(0.dp)) { Icon(Icons.Filled.Edit, null, modifier = Modifier.size(16.dp)); Spacer(Modifier.width(4.dp)); Text("Rol") }; Button(onClick = {}, modifier = Modifier.weight(1f).height(36.dp), colors = ButtonDefaults.buttonColors(containerColor = if(user.activo) HCEWarning else HCESuccess), contentPadding = PaddingValues(0.dp)) { Icon(if(user.activo) Icons.Filled.Block else Icons.Filled.Check, null, modifier = Modifier.size(16.dp)); Spacer(Modifier.width(4.dp)); Text(if(user.activo) "Desactivar" else "Activar") } }
                }
            }
        }
    }
}