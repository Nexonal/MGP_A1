package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.nyp.scaffoldingapp.Tab
import com.nyp.scaffoldingapp.data.Languages
import com.nyp.scaffoldingapp.data.UserApi
import com.nyp.scaffoldingapp.ui.user.UserViewModel
import com.nyp.scaffoldingapp.data.User
import androidx.activity.compose.BackHandler
import kotlinx.coroutines.delay
import androidx.compose.runtime.LaunchedEffect
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun Page1(user: List<User>, userViewModel: UserViewModel, onLoginSuccess: (User) -> Unit, modifier: Modifier = Modifier) {
    val accounts = remember { mutableStateListOf<User>() }
    var showSignupPage by remember { mutableStateOf(false)}
    var showLoginPage by remember { mutableStateOf(false)}
    var isUnauthorized by remember {
        mutableStateOf(false)
    }
    var isLoading by remember {
        mutableStateOf(false)
    }
    var loggedInUser by remember {
        mutableStateOf<User?>(null)
    }
    LaunchedEffect(isLoading) {
        if (isLoading) {

            // Simulate loading
            delay(2000.milliseconds)

            // Finish loading
            isLoading = false

            // Navigate to Page2
            loggedInUser?.let { user ->
                onLoginSuccess(user)
            }

        }
    }

    Column(
        modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("HOLA !", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(64.dp))

        //sign up ================================================
        Button(
            onClick = { showSignupPage = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("SIGNUP")
        }

        Spacer(Modifier.height(32.dp))


        //Log in====================================================
        Button(
            onClick = { showLoginPage = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("LOGIN")
        }
    }

    if (showSignupPage) {
        SignupScreen(
            accounts = accounts,
            userViewModel = userViewModel,
            onSignupSuccess = { signedUpName ->
                showSignupPage = false
            },
            onClose = { showSignupPage = false }
        )
    }

    if (showLoginPage) {
        LogInScreen(
            accounts = user,
            onLoginSuccess = { user ->
                showLoginPage = false
                loggedInUser = user
                isLoading = true
            },
            onClose = {
                showLoginPage = false
            }
        )
    }

    if (isUnauthorized) {
        Text(
            text = "401: Authentication Failed",
            color = Color.Red
        )
    }
    if (isLoading) {
        LoadingScreen()
    }
}


@Composable
private fun Placeholder(label: String, modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(label, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text(
            "Replace this with your own content.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}


//@Composable
//fun Counter() {
//    Column{
//        Spacer(Modifier.height(45.dp))
//        var count by remember { mutableStateOf(0) }
//        Button(onClick = { count++ }) {
//            Text("Tapped $count times")
//        }
//    }
//
//}

@Composable
fun SignupScreen(
    accounts: SnapshotStateList<User>,
    userViewModel: UserViewModel,
    onSignupSuccess: (String) -> Unit,
    onClose: () -> Unit
) {
    var name by rememberSaveable() { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var country by rememberSaveable { mutableStateOf("") }
    var language by rememberSaveable { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .width(400.dp)
                .height(500.dp)
                .background(color = Color.LightGray)
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ){
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        errorMessage = ""
                    },
                    label = { Text("Name: ") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        errorMessage = ""
                    },
                    label = { Text("Password: ") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = country,
                    onValueChange = {
                        country = it
                        errorMessage = ""
                    },
                    label = { Text("Country: ") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = language,
                    onValueChange = {
                        language = it
                        errorMessage = ""
                    },
                    label = { Text("Language: ") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                if (errorMessage.isNotEmpty()) {
                    Text(errorMessage, color = MaterialTheme.colorScheme.error)
                }

                Button(
                    onClick = {
                        if (name.isBlank() || password.isBlank() || country.isBlank() ||language.isBlank()) {
                            errorMessage = "Please fill in your details in every blank."
                        } else if (accounts.any { it.name == name }) {
                            errorMessage = "That name is already taken."
                        } else if(password.none { it.isDigit()}){
                            errorMessage = "Password must contain a number"
                        }else {
                            val newUser = User(
                                id = 0, name = name,
                                password = password,
                                country = country,
                                languagelist = listOf(
                                    Languages(languageName = language, proficiency = 0)
                                ),
                                Streak = 0, Credits = 0,
                                date_joined = " ",
                                experience = 0
                            )
                            onSignupSuccess(name)
                        }
                    }
                ) {
                    Text("Create Account")
                }

                // Button inside/below to close the box
                Button(onClick = onClose) {
                    Text("Close")
                }
            }
        }
    }
}


@Composable
fun LogInScreen(
    accounts: List<User>,
    onLoginSuccess: (User) -> Unit,
    onClose: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .size(400.dp)
                .background(color = Color.LightGray)
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ){
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        errorMessage = ""
                    },
                    label = { Text("Name: ") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        errorMessage = ""
                    },
                    label = { Text("Password: ") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                if (errorMessage.isNotEmpty()) {
                    Text(errorMessage, color = MaterialTheme.colorScheme.error)
                }

                Button(
                    onClick = {
                        val matchedUser = accounts.find {
                            it.name == name.trim() &&
                                    it.password == password
                        }
                        if (matchedUser != null) {
                            onLoginSuccess(matchedUser)
                        } else {
                            errorMessage = "Invalid name or password."
                        }

                    }
                ) {
                    Text("Log In")
                }

                Button(onClick = onClose) {
                    Text("Close")
                }
            }
        }
    }
}
