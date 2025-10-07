package com.example.formativa_1.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState

import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color


import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import com.airbnb.lottie.compose.*
import com.example.formativa_1.data.UserDataStore
import com.example.formativa_1.ui.theme.BlackBackground
import com.example.formativa_1.ui.theme.BlackButton
import com.example.formativa_1.ui.theme.WhiteButtonText
import com.example.formativa_1.ui.theme.WhiteText
import androidx.compose.material3.TextFieldDefaults
import com.example.formativa_1.ui.theme.ErrorRed
import com.example.formativa_1.ui.theme.GrayText

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun LoginScreen(
    onNavigate: (String) -> Unit,
    userPrefs: UserDataStore
) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }

    val composition by rememberLottieComposition(
        LottieCompositionSpec.Url("https://assets2.lottiefiles.com/packages/lf20_5ngs2ksb.json")
    )
    val progress by animateLottieCompositionAsState(
        composition,
        iterations = LottieConstants.IterateForever
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF2C2C2C), // Gris oscuro institucional
                        Color(0xFFB0B0B0)  // Gris claro institucional
                    )
                )
            )

    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Animación Lottie
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                if (composition == null) {
                    CircularProgressIndicator(color = WhiteText)
                } else {
                    LottieAnimation(
                        composition = composition,
                        progress = { progress },
                        modifier = Modifier.size(200.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Iniciar Sesión",
                    color = WhiteText,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Campo Usuario
            OutlinedTextField(
                value = usuario,
                onValueChange = { usuario = it },
                label = { Text("Usuario", color = WhiteText) },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedTextColor = WhiteText,
                    unfocusedTextColor = WhiteText,
                    cursorColor = WhiteText,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = WhiteText,
                    unfocusedIndicatorColor = GrayText,
                    focusedLabelColor = WhiteText,
                    unfocusedLabelColor = GrayText
                ),
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Campo Contraseña
            OutlinedTextField(
                value = contrasena,
                onValueChange = { contrasena = it; error = false },
                label = { Text("Contraseña", color = WhiteText) },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = TextFieldDefaults.colors(
                    focusedTextColor = WhiteText,
                    unfocusedTextColor = WhiteText,
                    cursorColor = WhiteText,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = WhiteText,
                    unfocusedIndicatorColor = GrayText,
                    focusedLabelColor = WhiteText,
                    unfocusedLabelColor = GrayText
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Botón Ingresar
            Button(
                onClick = {
                    error = !userPrefs.loginUser(usuario, contrasena)
                    if (!error) onNavigate("home")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = BlackButton,
                    contentColor = WhiteButtonText
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ingresar")
            }

            if (error) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Credenciales incorrectas",
                    color = ErrorRed,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            TextButton(onClick = { onNavigate("user_list") }) {
                Text("Ver usuarios registrados", color = WhiteText)
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(onClick = { onNavigate("register") }) {
                Text("¿No tienes cuenta? Regístrate", color = WhiteText)
            }

            TextButton(onClick = { onNavigate("recover_password") }) {
                Text("¿Olvidaste tu contraseña?", color = WhiteText)
            }
        }
    }}