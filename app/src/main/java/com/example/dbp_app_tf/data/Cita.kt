package com.example.dbp_app_tf.data

data class Cita(
    val id: Int,
    val pacienteId: Int,
    val pacienteNombre: String,
    val pacienteDni: String,
    val medicoNombre: String,
    val fecha: String,
    val horaInicio: String,
    val horaFin: String,
    val motivo: String,
    val observaciones: String?,
    val estado: String // "Pendiente", "Confirmada", "Atendida", "Cancelada"
)