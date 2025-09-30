package com.example.formativa_1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.ui.graphics.Color
import com.example.formativa_1.data.UserDataStore
import com.example.formativa_1.data.User
import com.example.formativa_1.ui.theme.WhiteText
import com.example.formativa_1.ui.theme.BlackBackground






@Composable
fun UserListScreen(userPrefs: UserDataStore) {
    val users = remember { mutableStateListOf<User>() }

    LaunchedEffect(Unit) {
        users.clear()
        users.addAll(userPrefs.getAllUsers())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Usuarios registrados", color = WhiteText, style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        users.forEach { user ->
            Text("👤 ${user.username} | 📧 ${user.email}", color = WhiteText)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}