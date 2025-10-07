package com.example.formativa_1.screens

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.formativa_1.data.UserDataStore
import com.example.formativa_1.permissions.isMicrophonePermissionGranted
import com.example.formativa_1.ui.theme.GrayText
import com.example.formativa_1.ui.theme.WhiteText
import com.example.formativa_1.ui.theme.DarkGrayBackground

data class Receta(
    val nombre: String,
    val descripcion: String,
    val recomendacionNutricional: String
)

@Composable
fun HomeScreen(
    userPrefs: UserDataStore,
    onNavigate: ((String) -> Unit)? = null
) {
    val context = LocalContext.current
    val activity = context as? Activity
    var username by remember { mutableStateOf("Cargando...") }
    var micPermissionGranted by remember { mutableStateOf(false) }
    var recetaSeleccionada by remember { mutableStateOf<Receta?>(null) }
    var diaReconocido by remember { mutableStateOf("") }
    var mostrarDialogoError by remember { mutableStateOf(false) }

    val recetasSemanales = listOf(
        Receta("Ensalada de quinoa", "Quinoa con verduras frescas", "Alta en fibra y proteína vegetal"),
        Receta("Pollo al horno", "Pollo sin piel con papas", "Proteína magra y bajo en grasa"),
        Receta("Guiso de lentejas", "Lentejas con zanahoria y apio", "Rica en hierro"),
        Receta("Tortilla de espinaca", "Huevos con espinaca", "Fuente de vitamina A y proteínas"),
        Receta("Pescado al vapor", "Merluza con arroz integral", "Omega-3 y carbohidratos complejos"),
        Receta("Sopa de verduras", "Zanahoria, zapallo y porotos verdes", "Ligera y rica en vitaminas"),
        Receta("Arroz con pollo", "Arroz integral con pollo y ensalada", "Energía equilibrada para cerrar la semana")
    )

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            micPermissionGranted = isGranted
            if (!isGranted) {
                Toast.makeText(context, "Permiso de micrófono denegado", Toast.LENGTH_SHORT).show()
            }
        }
    )

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
        onResult = { result ->
            val spokenText = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()

            if (spokenText != null) {
                diaReconocido = spokenText

                val receta = when (spokenText.lowercase()) {
                    "lunes" -> recetasSemanales.getOrNull(0)
                    "martes" -> recetasSemanales.getOrNull(1)
                    "miércoles" -> recetasSemanales.getOrNull(2)
                    "jueves" -> recetasSemanales.getOrNull(3)
                    "viernes" -> recetasSemanales.getOrNull(4)
                    "sábado" -> recetasSemanales.getOrNull(5)
                    "domingo" -> recetasSemanales.getOrNull(6)
                    else -> null
                }

                if (receta == null) {
                    mostrarDialogoError = true
                    recetaSeleccionada = null
                } else {
                    recetaSeleccionada = receta
                }
            }
        }
    )

    LaunchedEffect(Unit) {
        username = userPrefs.getCurrentUsername()

        if (isMicrophonePermissionGranted(context)) {
            micPermissionGranted = true
        } else {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    val speechSupported = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        .resolveActivity(context.packageManager) != null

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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Bienvenido: ",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = WhiteText
                )
                Text(
                    text = username,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                    color = WhiteText
                )
            }

            Text(
                text = if (micPermissionGranted) "Permiso de micrófono concedido ✅"
                else "Esperando permiso de micrófono ❌",
                color = WhiteText
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "¿De qué día de la semana quieres ver la receta (Lunes a Domingo)?",
                fontSize = 18.sp,
                color = WhiteText,
                textAlign = TextAlign.Center
            )

            Button(onClick = {
                if (!speechSupported) {
                    Toast.makeText(context, "Reconocimiento de voz no disponible en este dispositivo", Toast.LENGTH_LONG).show()
                    return@Button
                }

                if (micPermissionGranted) {
                    speechLauncher.launch(createSpeechIntent())
                } else {
                    Toast.makeText(context, "Permiso de micrófono requerido", Toast.LENGTH_SHORT).show()
                }
            }) {
                Text("Hablar")
            }

            recetaSeleccionada?.let { receta ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkGrayBackground)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Receta para el día: ${diaReconocido.replaceFirstChar { it.uppercase() }}",
                            fontWeight = FontWeight.Bold,
                            color = WhiteText
                        )
                        Text(receta.nombre, fontWeight = FontWeight.Bold, color = WhiteText)
                        Text(receta.descripcion, color = GrayText)
                        Text("Recomendación: ${receta.recomendacionNutricional}", color = GrayText)
                    }
                }
            }
        }

        if (mostrarDialogoError) {
            AlertDialog(
                onDismissRequest = { mostrarDialogoError = false },
                confirmButton = {
                    TextButton(onClick = { mostrarDialogoError = false }) {
                        Text("Entendido", color = WhiteText)
                    }
                },
                title = {
                    Text("Día no válido", fontWeight = FontWeight.Bold, color = WhiteText)
                },
                text = {
                    Text("Diga solamente el día de la semana para conocer la receta recomendada (Lunes a Domingo)", color = GrayText)
                },
                containerColor = DarkGrayBackground
            )
        }
    }
}

fun createSpeechIntent(): Intent {
    return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
        putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-ES")
        putExtra(RecognizerIntent.EXTRA_PROMPT, "Di un día de la semana para conocer la receta recomendada")
    }
}