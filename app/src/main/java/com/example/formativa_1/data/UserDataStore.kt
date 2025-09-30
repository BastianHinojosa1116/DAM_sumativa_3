package com.example.formativa_1.data

import android.content.ContentValues
import android.content.Context

class UserDataStore(context: Context) {

    private val dbHelper = UserDatabaseHelper(context)
    private var currentUsername: String? = null

    fun loginUser(username: String, password: String): Boolean {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            UserDatabaseHelper.TABLE_USERS,
            arrayOf(UserDatabaseHelper.COLUMN_PASSWORD),
            "${UserDatabaseHelper.COLUMN_USERNAME} = ?",
            arrayOf(username),
            null, null, null
        )

        val isValid = if (cursor.moveToFirst()) {
            val storedPassword = cursor.getString(0)
            storedPassword == password
        } else {
            false
        }

        cursor.close()
        if (isValid) currentUsername = username
        return isValid
    }


    fun getCurrentUsername(): String {
        return currentUsername ?: "Usuario"
    }


    fun registerUser(username: String, password: String, email: String): Boolean {
        if (username.isBlank()) return false
        if (password.length < 4) return false
        if (!email.contains("@") || !email.contains(".")) return false

        val db = dbHelper.readableDatabase

        // Verificar si el usuario ya existe
        val cursor = db.query(
            UserDatabaseHelper.TABLE_USERS,
            arrayOf(UserDatabaseHelper.COLUMN_USERNAME),
            "${UserDatabaseHelper.COLUMN_USERNAME} = ?",
            arrayOf(username),
            null, null, null
        )
        if (cursor.moveToFirst()) {
            cursor.close()
            return false
        }
        cursor.close()

        // Verificar límite de usuarios
        val countCursor = db.rawQuery("SELECT COUNT(*) FROM ${UserDatabaseHelper.TABLE_USERS}", null)
        countCursor.moveToFirst()
        val userCount = countCursor.getInt(0)
        countCursor.close()
        if (userCount >= 5) return false

        // Insertar nuevo usuario
        val values = ContentValues().apply {
            put(UserDatabaseHelper.COLUMN_USERNAME, username)
            put(UserDatabaseHelper.COLUMN_PASSWORD, password)
            put(UserDatabaseHelper.COLUMN_EMAIL, email)
        }
        val result = dbHelper.writableDatabase.insert(UserDatabaseHelper.TABLE_USERS, null, values)
        return result != -1L
    }

    // 🔄 Recuperar contraseña
    fun recoverPassword(username: String, newPassword: String): Boolean {
        val values = ContentValues().apply {
            put(UserDatabaseHelper.COLUMN_PASSWORD, newPassword)
        }
        val rows = dbHelper.writableDatabase.update(
            UserDatabaseHelper.TABLE_USERS,
            values,
            "${UserDatabaseHelper.COLUMN_USERNAME} = ?",
            arrayOf(username)
        )
        return rows > 0
    }

    // 🧹 Eliminar todos los usuarios
    fun deleteAllUsers() {
        dbHelper.writableDatabase.delete(UserDatabaseHelper.TABLE_USERS, null, null)
        currentUsername = null
    }


    fun getAllUsers(): List<User> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            UserDatabaseHelper.TABLE_USERS,
            arrayOf(
                UserDatabaseHelper.COLUMN_USERNAME,
                UserDatabaseHelper.COLUMN_PASSWORD,
                UserDatabaseHelper.COLUMN_EMAIL
            ),
            null, null, null, null, null
        )

        val users = mutableListOf<User>()
        while (cursor.moveToNext()) {
            val username = cursor.getString(0)
            val password = cursor.getString(1)
            val email = cursor.getString(2)
            users.add(User(username, password, email))
        }
        cursor.close()
        return users
    }


    fun validateUser(username: String, password: String): Boolean {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            UserDatabaseHelper.TABLE_USERS,
            arrayOf(UserDatabaseHelper.COLUMN_PASSWORD),
            "${UserDatabaseHelper.COLUMN_USERNAME} = ?",
            arrayOf(username),
            null, null, null
        )

        val isValid = if (cursor.moveToFirst()) {
            val storedPassword = cursor.getString(0)
            storedPassword == password
        } else {
            false
        }

        cursor.close()
        return isValid
    }
}