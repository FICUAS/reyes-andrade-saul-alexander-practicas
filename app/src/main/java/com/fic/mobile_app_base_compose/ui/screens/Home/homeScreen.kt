package com.fic.mobile_app_base_compose.ui.screens.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            // Cambio Visual 1: Color de fondo sutil para dar profundidad
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(all = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título
        Text(
            text = "Perfil de Usuario",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary // Cambio Visual 2: Color de marca
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Texto con Icono
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Email,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = "correo@ejemplo.com",
                modifier = Modifier.padding(start = 8.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Botón (Nuevo elemento)
        Button(
            onClick = { /* Acción aquí */ },
            shape = MaterialTheme.shapes.medium,
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            Text(text = "Cerrar Sesión")
        }
    }
}