package com.example.formativa_1.testlogic

import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.*

class UserRepositoryTest {

    private val dao = mock(UserDao::class.java)
    private val repo = UserRepository(dao)

    @Test
    fun `login exitoso con credenciales correctas`() {
        `when`(dao.getUser("bastian")).thenReturn(User("bastian", "clave123"))
        val resultado = repo.login("bastian", "clave123")
        assertTrue(resultado)
    }

    @Test
    fun `login falla con contraseña incorrecta`() {
        `when`(dao.getUser("bastian")).thenReturn(User("bastian", "clave123"))
        val resultado = repo.login("bastian", "claveIncorrecta")
        assertFalse(resultado)
    }

    @Test
    fun `login falla si el usuario no existe`() {
        `when`(dao.getUser("desconocido")).thenReturn(null)
        val resultado = repo.login("desconocido", "clave123")
        assertFalse(resultado)
    }
}