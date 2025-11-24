package com.example.dbp_app_tf.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
// Imports de tus paquetes
import com.example.dbp_app_tf.ui.screens.*
import com.example.dbp_app_tf.ui.screens.forms.*
import com.example.dbp_app_tf.ui.screens.admin.*

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = AppScreens.Login.route) {

        // 1. LOGIN
        composable(AppScreens.Login.route) {
            LoginScreen(
                onLoginSuccess = { navController.navigate(AppScreens.Dashboard.route) { popUpTo(0) } },
                onRegisterClick = { navController.navigate(AppScreens.Register.route) } // <--- AÑADIDO
            )
        }

        // 2. DASHBOARD
        composable(AppScreens.Dashboard.route) {
            DashboardScreen(
                onNavigateToPacientes = { navController.navigate(AppScreens.PacienteList.route) },
                onNavigateToCitas = { navController.navigate(AppScreens.CitaList.route) },
                onCitaClick = { id -> navController.navigate(AppScreens.CitaDetails.createRoute(id)) },

                // <--- PARÁMETROS AÑADIDOS:
                onNavigateToPerfil = { navController.navigate(AppScreens.Perfil.route) },
                onNavigateToCalendario = { navController.navigate(AppScreens.Calendario.route) },

                onLogout = { navController.navigate(AppScreens.Login.route) { popUpTo(0) } }
            )
        }

        // 3. LISTAS
        composable(AppScreens.PacienteList.route) {
            PacienteListScreen(onBackClick = { navController.popBackStack() })
        }

        composable(AppScreens.CitaList.route) {
            CitaListScreen(
                onCitaPendienteClick = { id -> navController.navigate(AppScreens.CitaDetails.createRoute(id)) },
                onHistoriaClick = { id -> navController.navigate(AppScreens.HistoriaDetails.createRoute(id)) },
                onBackClick = { navController.popBackStack() }
            )
        }

        // 4. ADMIN
        composable(AppScreens.UserManagement.route) {
            UserManagementScreen(onBackClick = { navController.popBackStack() })
        }

        // 5. DETALLES
        composable(
            route = AppScreens.CitaDetails.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            CitaDetailScreen(
                citaId = it.arguments?.getInt("id") ?: 0,
                onBackClick = { navController.popBackStack() },
                onAtenderClick = { navController.popBackStack() }
            )
        }

        composable(
            route = AppScreens.HistoriaDetails.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            HistoriaClinicaDetailsScreen(
                historiaId = it.arguments?.getInt("id") ?: 0,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = AppScreens.PacienteDetails.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {
            PacienteDetailScreen(
                pacienteId = it.arguments?.getInt("id") ?: 0,
                onBackClick = { navController.popBackStack() },
                onEditClick = { /* Ir a editar */ },
                onNuevaHistoriaClick = { navController.navigate(AppScreens.HistoriaCreate.route) }
            )
        }

        // 6. FORMULARIOS
        composable(AppScreens.PacienteCreate.route) {
            PacienteFormScreen(
                onBackClick = { navController.popBackStack() },
                onSaveClick = { navController.popBackStack() }
            )
        }
        composable(AppScreens.CitaCreate.route) {
            CitaFormScreen(
                onBackClick = { navController.popBackStack() },
                onSaveClick = { navController.popBackStack() }
            )
        }
        composable(AppScreens.HistoriaCreate.route) {
            HistoriaFormScreen(
                onBackClick = { navController.popBackStack() },
                onSaveClick = { navController.popBackStack() }
            )
        }

        // 7. NUEVAS PANTALLAS AGREGADAS AL NAVHOST
        composable(AppScreens.Register.route) {
            RegisterScreen(
                onRegisterSuccess = { navController.popBackStack() },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(AppScreens.Perfil.route) {
            PerfilScreen(
                onBackClick = { navController.popBackStack() },
                onLogout = { navController.navigate(AppScreens.Login.route) { popUpTo(0) } }
            )
        }

        composable(AppScreens.Calendario.route) {
            CalendarioScreen(
                onBackClick = { navController.popBackStack() },
                onCitaClick = { id -> navController.navigate(AppScreens.CitaDetails.createRoute(id)) }
            )
        }
    }
}