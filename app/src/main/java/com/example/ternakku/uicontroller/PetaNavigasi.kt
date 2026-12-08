package com.example.ternakku.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.uicontroller.route.DestinasiDetail
import com.example.ternakku.uicontroller.route.DestinasiEdit
import com.example.ternakku.uicontroller.route.DestinasiEntry
import com.example.ternakku.uicontroller.route.DestinasiHome
import com.example.ternakku.uicontroller.route.DestinasiLogin
import com.example.ternakku.uicontroller.route.DestinasiRegister
import com.example.ternakku.view.DetailHewanScreen
import com.example.ternakku.view.EditHewanScreen
import com.example.ternakku.view.EntryHewanScreen
import com.example.ternakku.view.HomeScreen
import com.example.ternakku.view.LoginScreen
import com.example.ternakku.view.RegisterScreen

@Composable
fun TernakApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route,   // aplikasi selalu dimulai dari Login
        modifier = modifier
    ) {
        composable(DestinasiLogin.route) {
            LoginScreen(
                navigateToHome = {
                    // Setelah login, halaman Login dihapus dari riwayat
                    // supaya tombol back tidak kembali ke Login
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                },
                navigateToRegister = { navController.navigate(DestinasiRegister.route) }
            )
        }

        composable(DestinasiRegister.route) {
            RegisterScreen(
                navigateToLogin = { navController.popBackStack() }
            )
        }

        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                onDetailClick = { id -> navController.navigate("${DestinasiDetail.route}/$id") },
                navigateToLogin = {
                    // Logout / token habis: hapus Home dari riwayat, kembali ke Login
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(DestinasiHome.route) { inclusive = true }
                    }
                }
            )
        }

        composable(DestinasiEntry.route) {
            EntryHewanScreen(
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            DetailHewanScreen(
                navigateToEditItem = { navController.navigate("${DestinasiEdit.route}/$it") },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            EditHewanScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}