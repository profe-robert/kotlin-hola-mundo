package com.proferoberto.apprefactorizada.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.proferoberto.apprefactorizada.NavRoutes
import com.proferoberto.apprefactorizada.ui.components.*

@Composable
fun DetailScreen(navController: NavController) {

    Scaffold(
        topBar = {
            BarraSuperior("Detalle de Producto")
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Guitarra Eléctrica Fender Stratocaster")
            Logo(Modifier.height(200.dp))

            Button(onClick = { navController.navigate(NavRoutes.PROFILE) }) {
                Text("Ver Perfil del Comprador")
            }
        }
    }
}