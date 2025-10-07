package com.example.formativa_1.testlogic

class UserRepository(private val dao: UserDao) {
    fun login(username: String, password: String): Boolean {
        val user = dao.getUser(username)
        return user?.password == password
    }
}