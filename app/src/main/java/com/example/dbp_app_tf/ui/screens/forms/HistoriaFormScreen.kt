package com.example.dbp_app_tf.ui.screens.forms

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.dbp_app_tf.ui.components.HCEButton
import com.example.dbp_app_tf.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoriaFormScreen(onBackClick: () -> Unit, onSaveClick: () -> Unit) {
    var diagnostico by remember { mutableStateOf("") }; var tratamiento by remember { mutableStateOf("") }
    Scaffold(
        topBar = { TopAppBar(title = { Text("Nueva Historia", color = Color.White) }, navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = HCEPrimaryDark)) },
        containerColor = HCEBackground
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Consulta", style = MaterialTheme.typography.titleMedium, color = HCETextPrimary)
            OutlinedTextField(value = diagnostico, onValueChange = { diagnostico = it }, label = { Text("Diagnóstico") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            Text("Tratamiento", style = MaterialTheme.typography.titleMedium, color = HCETextPrimary)
            OutlinedTextField(value = tratamiento, onValueChange = { tratamiento = it }, label = { Text("Indicaciones") }, modifier = Modifier.fillMaxWidth(), minLines = 4)
            Spacer(modifier = Modifier.height(16.dp))
            HCEButton("Guardar", onClick = onSaveClick, icon = Icons.Filled.Save, modifier = Modifier.fillMaxWidth())
        }
    }
}