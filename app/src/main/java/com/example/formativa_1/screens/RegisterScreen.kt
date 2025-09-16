package com.example.formativa_1.screens

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.formativa_1.data.UserDataStore
import com.example.formativa_1.ui.theme.BlackBackground
import com.example.formativa_1.ui.theme.BlackButton
import com.example.formativa_1.ui.theme.WhiteButtonText
import com.example.formativa_1.ui.theme.WhiteText
import androidx.compose.material3.OutlinedTextFieldDefaults


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun RegisterScreen(
    onNavigate: (String) -> Unit,
    userPrefs: UserDataStore
) {
    val context = LocalContext.current
    var usuario by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "Registro",
            style = MaterialTheme.typography.titleLarge,
            color = WhiteText
        )

        // Campo Usuario
        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it },
            label = { Text("Usuario") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = WhiteText,
                unfocusedTextColor = WhiteText,
                cursorColor = WhiteText,
                focusedContainerColor = BlackBackground,
                unfocusedContainerColor = BlackBackground,
                focusedBorderColor = WhiteText,
                unfocusedBorderColor = WhiteText,
                focusedLabelColor = WhiteText,
                unfocusedLabelColor = WhiteText
            )
        )

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo electrónico", color = WhiteText) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = WhiteText,
                unfocusedTextColor = WhiteText,
                cursorColor = WhiteText,
                focusedContainerColor = BlackBackground,
                unfocusedContainerColor = BlackBackground,
                focusedBorderColor = WhiteText,
                unfocusedBorderColor = WhiteText,
                focusedLabelColor = WhiteText,
                unfocusedLabelColor = WhiteText
            )
        )

// Campo Contraseña
        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña", color = WhiteText) },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = WhiteText,
                unfocusedTextColor = WhiteText,
                cursorColor = WhiteText,
                focusedContainerColor = BlackBackground,
                unfocusedContainerColor = BlackBackground,
                focusedBorderColor = WhiteText,
                unfocusedBorderColor = WhiteText,
                focusedLabelColor = WhiteText,
                unfocusedLabelColor = WhiteText
            )
        )

        // Botón Registrarse
        Button(
            onClick = {
                when {
                    usuario.isBlank() || correo.isBlank() || contrasena.isBlank() -> {
                        Toast.makeText(context, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                    }
                    else -> {
                        val success = userPrefs.registerUser(usuario, contrasena, correo)
                        if (success) {
                            Toast.makeText(context, "Usuario registrado exitosamente", Toast.LENGTH_SHORT).show()
                            onNavigate("login")
                        } else {
                            Toast.makeText(context, "Límite de 5 usuarios alcanzado", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = BlackButton,
                contentColor = WhiteButtonText
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrarse")
        }

        // Volver al login
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onNavigate("login") }
                .padding(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Icono volver",
                tint = WhiteText,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Volver al login", color = WhiteText)
        }
    }
    // Botón Eliminar todos los usuarios
    Button(
        onClick = {
            userPrefs.deleteAllUsers()
            Toast.makeText(context, "Todos los usuarios han sido eliminados", Toast.LENGTH_SHORT).show()
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.error,
            contentColor = WhiteButtonText
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Eliminar todos los usuarios")
    }
}
