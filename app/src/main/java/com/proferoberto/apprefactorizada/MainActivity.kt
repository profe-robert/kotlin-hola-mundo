package com.proferoberto.apprefactorizada

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.proferoberto.apprefactorizada.data.database.DatabaseProvider
import com.proferoberto.apprefactorizada.repository.ProductoRepository
import com.proferoberto.apprefactorizada.ui.screens.*
import com.proferoberto.apprefactorizada.ui.theme.AppRefactorizadaTheme
import com.proferoberto.apprefactorizada.viewmodel.FormViewModel
import com.proferoberto.apprefactorizada.viewmodel.HomeViewModel
import com.proferoberto.apprefactorizada.viewmodel.HomeViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppRefactorizadaTheme {

                val navController = rememberNavController()

                // Construcción de el ViewModel con FACTORY (la misma instancia para todas las pantallas)
                val context = LocalContext.current
                val db = remember { DatabaseProvider.getDatabase(context) }
                val repository = remember { ProductoRepository(db.productoDao()) }

                val homeViewModel: HomeViewModel = viewModel(
                    factory = HomeViewModelFactory(repository)
                )

                NavHost(
                    navController = navController,
                    startDestination = NavRoutes.HOME
                ) {

                    composable(NavRoutes.HOME) {
                        HomeScreen(
                            navController = navController,
                            viewModel = homeViewModel,
                            onNavigateAdd = {
                                navController.navigate(NavRoutes.ADD_PRODUCT)
                            }
                        )
                    }

                    composable(NavRoutes.DETAIL) {
                        DetailScreen(navController)
                    }

                    composable(NavRoutes.PROFILE) {
                        ProfileScreen(navController)
                    }

                    composable(NavRoutes.ADD_PRODUCT) {
                        val context = LocalContext.current
                        val db = remember { DatabaseProvider.getDatabase(context) }
                        val repository = remember { ProductoRepository(db.productoDao()) }

                        val homeViewModel: HomeViewModel = viewModel(
                            factory = HomeViewModelFactory(repository)
                        )

                        AddProductScreen(
                            homeViewModel = homeViewModel,
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    navigation(
                        route = NavRoutes.FORM_GRAPH,
                        startDestination = NavRoutes.FORM
                    ) {
                        composable(NavRoutes.FORM) { backStackEntry ->
                            // obtenemos el ViewModel scoped al FORM_GRAPH
                            val parentEntry = remember(backStackEntry) {
                                navController.getBackStackEntry(NavRoutes.FORM_GRAPH)
                            }
                            val vm: FormViewModel = viewModel(parentEntry)
                            FormScreen(navController, vm)
                        }

                        composable(NavRoutes.CONFIRM) { backStackEntry ->
                            val parentEntry = remember(backStackEntry) {
                                navController.getBackStackEntry(NavRoutes.FORM_GRAPH)
                            }
                            val vm: FormViewModel = viewModel(parentEntry)
                            ConfirmScreen(navController, vm) // ← sin parámetros, leemos del VM
                        }
                    }
                }

            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    AppRefactorizadaTheme {
//        val navController = rememberNavController()
//
//        HomeScreen(
//            navController,
//            onNavigateAdd =  { /* pendiente */ }
//        )
//        // FormScreen(navController)
//        // ConfirmScreen(navController, "Robert", "robert@gmail.com")
//    }
//}