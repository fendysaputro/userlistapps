package com.example.user_list_apps

import com.example.user_list_apps.data.model.User
import com.example.user_list_apps.data.repository.UserRepository
import com.example.user_list_apps.service.ApiService
import io.mockk.coEvery
import io.mockk.mockk
import org.junit.Test
import org.junit.Assert.*
import kotlinx.coroutines.test.runTest

/**
 * Created by Phephen on 06/11/2025.
 */
class UserRepositoryTest {

    private val apiService = mockk<ApiService>()
    private val repository = UserRepository()

    @Test
    fun `fetchUser return success`() = runTest {
        //mock data
        val mockUser = listOf(User(1, "Fendy", "vidis194@gmail.com"))
        coEvery { apiService.getUsers() } returns mockUser

        val result = repository.fetchUsers()

        assertTrue(result.isSuccess)
        assertEquals("vidis194@gmail.com", result.getOrNull()?.first()?.email)
    }
}