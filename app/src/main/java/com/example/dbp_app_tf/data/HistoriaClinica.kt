package com.example.dbp_app_tf.data

data class HistoriaClinica(
    val id: Int,
    val pacienteId: Int,
    val pacienteNombre: String,
    val pacienteDni: String,
    val medicoNombre: String,
    val fechaAtencion: String,
    val fechaCreacion: String,
    // Consulta
    val motivoConsulta: String,
    val diagnostico: String,
    // Signos Vitales
    val presionArterial: String?,
    val temperatura: String?,
    val peso: String?,
    val altura: String?,
    // Tratamiento
    val tratamiento: String,
    val observaciones: String?
)