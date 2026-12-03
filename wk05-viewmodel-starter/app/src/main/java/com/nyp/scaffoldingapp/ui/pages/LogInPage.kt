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
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.scaleIn
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable

fun Page1(
    user: List<User>,
    userViewModel: UserViewModel,
    onLoginSuccess: (User) -> Unit,
    modifier: Modifier = Modifier
) {
    val accounts = remember { mutableStateListOf<User>() }

    var showSignupPage by remember { mutableStateOf(false) }
    var showLoginPage by remember { mutableStateOf(false) }
    var isUnauthorized by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var loggedInUser by remember { mutableStateOf<User?>(null) }

    // Entrance animation states
    var showBackground by remember { mutableStateOf(false) }
    var showHeading by remember { mutableStateOf(false) }
    var showIllustration by remember { mutableStateOf(false) }
    var showSubtitle by remember { mutableStateOf(false) }
    var showSignupButton by remember { mutableStateOf(false) }
    var showLoginButton by remember { mutableStateOf(false) }

    // Background fade-in
    val backgroundAlpha by animateFloatAsState(
        targetValue = if (showBackground) 1f else 0f,
        animationSpec = tween(300),
        label = "background"
    )

    // Staggered entrance sequence
    LaunchedEffect(Unit) {
        showBackground = true

        delay(300.milliseconds)
        showHeading = true

        delay(400.milliseconds)
        showIllustration = true

        delay(400.milliseconds)
        showSubtitle = true

        delay(300.milliseconds)
        showSignupButton = true

        delay(150.milliseconds)
        showLoginButton = true
    }

    // Login loading and navigation
    LaunchedEffect(isLoading) {
        if (isLoading) {
            delay(2000.milliseconds)
            isLoading = false

            loggedInUser?.let { user ->
                onLoginSuccess(user)
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {

        // Gradient background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .alpha(backgroundAlpha)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF21145C),
                            Color(0xFF4935A8),
                            Color(0xFF167DAD)
                        )
                    )
                )
        )

        // Main welcome content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // 1. Welcome heading
            AnimatedVisibility(
                visible = showHeading,
                enter = fadeIn(tween(400)) +
                        slideInVertically(
                            animationSpec = tween(400),
                            initialOffsetY = { -it / 2 }
                        )
            ) {
                Text(
                    text = "HOLA!",
                    fontSize = 56.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }

            Spacer(Modifier.height(24.dp))

            // 2. Globe illustration
            AnimatedVisibility(
                visible = showIllustration,
                enter = fadeIn(tween(400)) +
                        scaleIn(
                            initialScale = 0.5f,
                            animationSpec = tween(400)
                        )
            ) {
                LanguageIllustration()
            }

            Spacer(Modifier.height(24.dp))

            // 3. Subtitle
            AnimatedVisibility(
                visible = showSubtitle,
                enter = fadeIn(tween(300)) +
                        slideInVertically(
                            animationSpec = tween(300),
                            initialOffsetY = { it / 3 }
                        )
            ) {
                Text(
                    text = "Your journey to a new language starts here.",
                    fontSize = 16.sp,
                    color = Color.White.copy(alpha = 0.9f),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }

            Spacer(Modifier.height(48.dp))

            // 4. Signup button
            AnimatedVisibility(
                visible = showSignupButton,
                enter = fadeIn(tween(350)) +
                        slideInVertically(
                            animationSpec = tween(350),
                            initialOffsetY = { it }
                        )
            ) {
                Button(
                    onClick = { showSignupPage = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFB74D)
                    )
                ) {
                    Text(
                        text = "SIGN UP",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF29204F)
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            // 5. Login button
            AnimatedVisibility(
                visible = showLoginButton,
                enter = fadeIn(tween(350)) +
                        slideInVertically(
                            animationSpec = tween(350),
                            initialOffsetY = { it }
                        )
            ) {
                Button(
                    onClick = { showLoginPage = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.18f)
                    )
                ) {
                    Text(
                        text = "LOGIN",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

        // Signup dialog
        if (showSignupPage) {
            SignupScreen(
                accounts = accounts,
                userViewModel = userViewModel,
                onSignupSuccess = {
                    showSignupPage = false
                },
                onClose = {
                    showSignupPage = false
                }
            )
        }

        // Login dialog
        if (showLoginPage) {
            LogInScreen(
                accounts = user,
                onLoginSuccess = { loggedUser ->
                    showLoginPage = false
                    loggedInUser = loggedUser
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
                color = Color.Red,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }

        if (isLoading) {
            LoadingScreen()
        }
    }
}



@Composable
fun LanguageIllustration() {

    Box(
        modifier = Modifier.size(190.dp),
        contentAlignment = Alignment.Center
    ) {

        // Main globe background
        Box(
            modifier = Modifier
                .size(150.dp)
                .background(
                    color = Color.White.copy(alpha = 0.15f),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🌍",
                fontSize = 85.sp
            )
        }

        // Floating language bubbles

        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .size(55.dp)
                .background(
                    Color(0xFFFFB74D),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("Hola!", fontWeight = FontWeight.Bold,
                color = Color(0xFF29204F), fontSize = 12.sp)
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(55.dp)
                .background(
                    Color(0xFF80DEEA),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("你好", fontWeight = FontWeight.Bold,
                color = Color(0xFF164B64), fontSize = 14.sp)
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .size(55.dp)
                .background(
                    Color(0xFFE1BEE7),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("Ciao!", fontWeight = FontWeight.Bold,
                color = Color(0xFF542C69), fontSize = 12.sp)
        }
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
