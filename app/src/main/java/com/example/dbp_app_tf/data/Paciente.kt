package com.example.dbp_app_tf.data

data class Paciente(
    val id: Int,
    val dni: String,
    val nombres: String,
    val apellidos: String,
    val edad: Int,
    val telefono: String?,
    val sexo: String
) {
    fun nombreCompleto() = "$nombres $apellidos"
}