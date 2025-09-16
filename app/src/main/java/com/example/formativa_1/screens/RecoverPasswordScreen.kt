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
import com.example.formativa_1.ui.theme.GrayText
import com.example.formativa_1.ui.theme.WhiteText
import kotlinx.coroutines.launch

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun RecoverPasswordScreen(
    onNavigate: (String) -> Unit,
    userPrefs: UserDataStore
) {
    val context = LocalContext.current
    var username by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Recuperar contraseña", style = MaterialTheme.typography.titleLarge, color = WhiteText)

        // Campo Usuario
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Usuario", color = WhiteText) },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedTextColor = WhiteText,
                unfocusedTextColor = WhiteText,
                cursorColor = WhiteText,
                focusedContainerColor = BlackBackground,
                unfocusedContainerColor = BlackBackground,
                focusedIndicatorColor = WhiteText,
                unfocusedIndicatorColor = GrayText,
                focusedLabelColor = WhiteText,
                unfocusedLabelColor = GrayText
            )
        )


        // Campo Nueva Contraseña
        OutlinedTextField(
            value = newPassword,
            onValueChange = { newPassword = it },
            label = { Text("Nueva contraseña", color = WhiteText) },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedTextColor = WhiteText,
                unfocusedTextColor = WhiteText,
                cursorColor = WhiteText,
                focusedContainerColor = BlackBackground,
                unfocusedContainerColor = BlackBackground,
                focusedIndicatorColor = WhiteText,
                unfocusedIndicatorColor = GrayText,
                focusedLabelColor = WhiteText,
                unfocusedLabelColor = GrayText
            )
        )

        // Campo Confirmar Contraseña
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Confirmar contraseña", color = WhiteText) },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedTextColor = WhiteText,
                unfocusedTextColor = WhiteText,
                cursorColor = WhiteText,
                focusedContainerColor = BlackBackground,
                unfocusedContainerColor = BlackBackground,
                focusedIndicatorColor = WhiteText,
                unfocusedIndicatorColor = GrayText,
                focusedLabelColor = WhiteText,
                unfocusedLabelColor = GrayText
            )
        )

        // Botón Actualizar
        Button(
            onClick = {
                when {
                    username.isBlank() -> Toast.makeText(context, "Ingresa un usuario", Toast.LENGTH_SHORT).show()
                    newPassword.isBlank() || confirmPassword.isBlank() -> Toast.makeText(context, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                    newPassword != confirmPassword -> Toast.makeText(context, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                    else -> {
                        val success = userPrefs.recoverPassword(username, newPassword)
                        if (success) {
                            Toast.makeText(context, "Contraseña actualizada", Toast.LENGTH_SHORT).show()
                            onNavigate("login")
                        } else {
                            Toast.makeText(context, "Usuario no encontrado", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Actualizar")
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
}
