package com.example.dbp_app_tf.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.dbp_app_tf.data.Paciente
import com.example.dbp_app_tf.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PacienteListScreen(onBackClick: () -> Unit) {
    val pacientes = listOf(Paciente(1, "12345678", "Juan", "Perez", 30, "999888777", "M"))
    Scaffold(
        topBar = { TopAppBar(title = { Text("Pacientes", color = Color.White) }, navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Atrás", tint = Color.White) } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)) },
        containerColor = HCEBackground
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth().padding(16.dp), placeholder = { Text("Buscar...") }, leadingIcon = { Icon(Icons.Filled.Search, null) })
            LazyColumn {
                items(pacientes) { paciente ->
                    ListItem(headlineContent = { Text(paciente.nombreCompleto()) }, supportingContent = { Text("DNI: ${paciente.dni}") }, leadingContent = { Box(modifier = Modifier.size(40.dp).background(Color(0xFFE0E7FF), CircleShape), contentAlignment = Alignment.Center) { Icon(Icons.Filled.Person, null, tint = HCEPrimary) } })
                    HorizontalDivider(color = HCEBorder)
                }
            }
        }
    }
}