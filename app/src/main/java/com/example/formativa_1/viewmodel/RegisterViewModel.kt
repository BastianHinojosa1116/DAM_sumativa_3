package com.example.formativa_1.viewmodel

import androidx.lifecycle.ViewModel
import com.example.formativa_1.data.UserDataStore

class RegisterViewModel(private val userDataStore: UserDataStore) : ViewModel() {

    fun registerUser(username: String, password: String, email: String): Boolean {
        return userDataStore.registerUser(username, password, email)
    }

    fun deleteAllUsers() {
        userDataStore.deleteAllUsers()
    }
}