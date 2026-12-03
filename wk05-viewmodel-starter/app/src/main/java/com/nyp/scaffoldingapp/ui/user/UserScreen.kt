package com.nyp.scaffoldingapp.ui.user

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nyp.scaffoldingapp.data.User
import com.nyp.scaffoldingapp.data.UiState
import androidx.compose.runtime.DisposableEffect

@Composable
fun UserScreen(
    modifier: Modifier = Modifier,
    viewModel: UserViewModel = viewModel()          // the same ViewModel survives rotation
) {
    // Subscribe: whenever the ViewModel sets a new state, this screen recomposes.
    val state by viewModel.state.collectAsState()
    DisposableEffect(viewModel) {
        onDispose {
            viewModel.cancelLoad()
        }
    }

    Box(modifier.fillMaxSize().padding(24.dp)) {
        // "val current = state" is needed: Kotlin cannot smart-cast a delegated property.
        when (val current = state) {
            is UiState.Loading -> Skeleton()
            is UiState.Ready -> UserContent(current.users)
            is UiState.Failed -> ErrorMessage(current.message, onRetry = viewModel::load)
        }
    }

}

@Composable
private fun Skeleton() {
    Box(Modifier.height(20.dp).fillMaxWidth(0.6f)
        .background(MaterialTheme.colorScheme.surfaceVariant))

    Text("Loading…")
}

@Composable
private fun UserContent(users: List<User>) {
    Column {
        users.forEach { user ->
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
private fun ErrorMessage(message: String, onRetry: () -> Unit) {
    Column {
        Text(
            text = "Something went wrong",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.error
        )

        Text(
            text = message
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = onRetry
        ) {
            Text("Try Again")
        }
    }
}
