package com.example.pertemuan11.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pertemuan11.uicontroller.route.DestinasiDetail
import com.example.pertemuan11.uicontroller.route.DestinasiEdit
import com.example.pertemuan11.uicontroller.route.DestinasiEntry
import com.example.pertemuan11.uicontroller.route.DestinasiHome
import com.example.pertemuan11.view.HalamanDetail
import com.example.pertemuan11.view.HalamanEdit
import com.example.pertemuan11.view.HalamanEntry
import com.example.pertemuan11.view.HalamanHome

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(
        navController = navController,
        modifier = modifier
    )
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HalamanHome(
                navigateToItemEntry = {
                    navController.navigate(DestinasiEntry.route)
                },
                navigateToItemUpdate = { id ->
                    navController.navigate(
                        "${DestinasiDetail.route}/$id"
                    )
                }
            )
        }

        composable(DestinasiEntry.route) {
            HalamanEntry(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetail.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanDetail(
                navigateToEditItem = { id ->
                    navController.navigate(
                        "${DestinasiEdit.route}/$id"
                    )
                },
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiEdit.itemIdArg) {
                    type = NavType.IntType
                }
            )
        ) {
            HalamanEdit(
                navigateBack = {
                    navController.popBackStack()
                },
                onNavigateUp = {
                    navController.navigateUp()
                }
            )
        }
    }
}
