package com.example.formativa_1.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

// Clase de usuario
data class User(
    val username: String,
    var password: String,
    val email: String
)

class UserDataStore {

    // Lista de usuarios
    private val _users = MutableStateFlow<MutableList<User>>(mutableListOf())
    val users: StateFlow<List<User>> = _users

    // usuario logueado actualmente
    private var currentUserIndex: Int? = null

    // Login
    fun loginUser(username: String, password: String): Boolean {
        val index = _users.value.indexOfFirst { it.username == username && it.password == password }
        return if (index != -1) {
            currentUserIndex = index
            true
        } else {
            false
        }
    }

    // Obtener usuario logueado
    fun getCurrentUsername(): String {
        return currentUserIndex?.let { _users.value[it].username } ?: "Usuario"
    }

    // Registrar usuario (máximo 5)
    fun registerUser(username: String, password: String, email: String): Boolean {
        val currentUsers = _users.value.toMutableList()

        //VALIDO QUE EL CAMPO NO ESTE EN BLANCO
        if (username.isBlank()) return false

        //VALIDO QUE LA CONTRASEÑA TENGA 4 O MAS CARACTER
        if (password.length < 4) return false

        //VALIDO QUE TENGA UNA ESTRUCTURA DE CORREO, COMO POR EJ @
        if (!email.contains("@") || !email.contains(".")) return false

        //VALIDO USUARIO UNICO
        if (currentUsers.any { it.username == username }) return false

        //LIMITE DE USUARIO ES 5
        return if (currentUsers.size < 5) {
            currentUsers.add(User(username, password, email))
            _users.value = currentUsers
            true
        } else {
            false // límite de usuarios alcanzado
        }
    }


    // Recuperar contraseña
    fun recoverPassword(username: String, newPassword: String): Boolean {
        val currentUsers = _users.value.toMutableList()
        val user = currentUsers.find { it.username == username }
        return if (user != null) {
            user.password = newPassword
            _users.value = currentUsers
            true
        } else {
            false
        }
    }

    // Eliminar todos los usuarios
    fun deleteAllUsers() {
        _users.value = mutableListOf()
        currentUserIndex = null
    }
}
