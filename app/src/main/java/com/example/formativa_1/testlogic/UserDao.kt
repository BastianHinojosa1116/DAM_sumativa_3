package com.example.formativa_1.testlogic

interface UserDao {
    fun getUser(username: String): User?
}