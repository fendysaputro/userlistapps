package com.example.user_list_apps.data.repository

import com.example.user_list_apps.data.model.User
import com.example.user_list_apps.service.ApiClient

/**
 * Created by Phephen on 16/09/2025.
 */
class UserRepository {
    private val api = ApiClient.apiService

    suspend fun fetchUsers(): Result<List<User>> {
        return try {
            val response = api.getUsers()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
