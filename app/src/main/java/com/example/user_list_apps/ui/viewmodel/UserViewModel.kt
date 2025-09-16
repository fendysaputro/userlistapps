package com.example.user_list_apps.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.user_list_apps.data.model.User
import com.example.user_list_apps.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

/**
 * Created by Phephen on 16/09/2025.
 */

sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<User>) : UserUiState()
    data class Error(val message: String) : UserUiState()
}

class UserViewModel : ViewModel() {
    private val repository = UserRepository()

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState

    init {
        getUsers()
    }

    fun getUsers() {
        _uiState.value = UserUiState.Loading
        viewModelScope.launch {
            val result = repository.fetchUsers()
            _uiState.value = result.fold(
                onSuccess = { UserUiState.Success(it) },
                onFailure = { UserUiState.Error(it.message ?: "Unknown error") }
            )
        }
    }
}