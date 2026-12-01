package com.nyp.scaffoldingapp.data

import android.os.Message

sealed interface UiState {

    data object Loading : UiState

    data class Ready(
        val users: List<User>

    ) : UiState

    data class Failed(
        val message: String
    ) : UiState
}