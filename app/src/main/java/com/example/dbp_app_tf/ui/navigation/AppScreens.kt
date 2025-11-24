package com.example.dbp_app_tf.ui.navigation

sealed class AppScreens(val route: String) {
    // Autenticación
    data object Login : AppScreens("login")
    data object Register : AppScreens("register") // <--- NUEVA RUTA

    // Principal
    data object Dashboard : AppScreens("dashboard")
    data object Perfil : AppScreens("perfil")         // <--- NUEVA RUTA
    data object Calendario : AppScreens("calendario") // <--- NUEVA RUTA

    // Listados
    data object PacienteList : AppScreens("paciente_list")
    data object CitaList : AppScreens("cita_list")
    data object UserManagement : AppScreens("user_management")

    // Formularios
    data object PacienteCreate : AppScreens("paciente_create")
    data object CitaCreate : AppScreens("cita_create")
    data object HistoriaCreate : AppScreens("historia_create")

    // Detalles con parámetros
    data object CitaDetails : AppScreens("cita_details/{id}") {
        fun createRoute(id: Int) = "cita_details/$id"
    }
    data object HistoriaDetails : AppScreens("historia_details/{id}") {
        fun createRoute(id: Int) = "historia_details/$id"
    }
    data object PacienteDetails : AppScreens("paciente_details/{id}") {
        fun createRoute(id: Int) = "paciente_details/$id"
    }
}