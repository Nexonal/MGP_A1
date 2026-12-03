package com.nyp.scaffoldingapp.ui.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nyp.scaffoldingapp.data.UserApi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.nyp.scaffoldingapp.data.UiState
import com.nyp.scaffoldingapp.data.UnauthorizedException
import com.nyp.scaffoldingapp.data.User
import kotlinx.coroutines.Job

class UserViewModel : ViewModel() {
    private var authenticationRejected = false
    private var loadJob: Job? = null

    // Private and mutable inside; public and read-only outside.
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state
    init {
        load()
    }
    fun load() {
        if (authenticationRejected) {
            return
        }

        loadJob = viewModelScope.launch {
            _state.value = UiState.Loading


            try {
                val user = UserApi.fetchUser()
                _state.value = UiState.Ready(user)

            } catch (e: CancellationException) {
                throw e
            }
            catch (e: UnauthorizedException) {

                // Remember that authentication failed
                authenticationRejected = true

                _state.value = UiState.Failed(
                    "Authentication Failed (401). Please check your API account."
                )

            } catch (e: Exception) {
                _state.value = UiState.Failed(
                    "Unable to load your profile. Please try again."
                )
            }
        }
    }
    fun cancelLoad() {
        loadJob?.cancel()
        loadJob = null
    }
//    fun updateUser(user: User) {
//        viewModelScope.launch {
//            try {
//                val updatedUser = UserApi.updateUser(user)
//
//                _state.value = UiState.Ready(updatedUser)
//
//            } catch (e: CancellationException) {
//                throw e
//            } catch (e: Exception) {
//                _state.value = UiState.Failed(
//                    "Unable to update your profile."
//                )
//            }
//        }
//    }
    fun createUser(user: User, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val newUser = UserApi.createUser(user)
                _state.value = UiState.Ready(listOf(newUser))
                onSuccess()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = UiState.Failed(
                    "Unable to create user: ${e.message}"
                )
            }
        }
    }
}
