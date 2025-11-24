package com.example.dbp_app_tf.data

data class DashboardData(
    // Estadísticas
    val totalPacientes: Int = 0,
    val totalCitas: Int = 0,
    val citasPendientes: Int = 0,
    val citasHoy: Int = 0,
    val citasConfirmadas: Int = 0,
    val historiasClinicas: Int = 0,
    val totalMedicos: Int = 0,

    // Listas
    val proximasCitas: List<Cita> = emptyList(),

    // Específico Paciente
    val proximaCitaDestacada: Cita? = null,

    // Info Usuario
    val userName: String = "Usuario",
    val userRole: String = "Paciente" // "Administrador", "Medico", "Paciente"
)