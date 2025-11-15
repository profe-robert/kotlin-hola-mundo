package com.proferoberto.apprefactorizada.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import com.proferoberto.apprefactorizada.NavRoutes
import com.proferoberto.apprefactorizada.viewmodel.FormViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmScreen(navController: NavController, viewModel: FormViewModel) {
    val form = viewModel.form

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Confirmación") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Revisa tus datos:", style = MaterialTheme.typography.titleMedium)
                Text("• Nombre: ${form.name}")
                Text("• Email: ${form.email}")
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.weight(1f)
                ) { Text("Editar") }

                Button(
                    onClick = { navController.navigate(NavRoutes.HOME) },
                    modifier = Modifier.weight(1f)
                ) { Text("Confirmar") }
            }
        }
    }
}
