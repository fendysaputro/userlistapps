package com.example.user_list_apps.service

import com.example.user_list_apps.data.model.User
import retrofit2.http.GET

/**
 * Created by Phephen on 16/09/2025.
 */
interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}