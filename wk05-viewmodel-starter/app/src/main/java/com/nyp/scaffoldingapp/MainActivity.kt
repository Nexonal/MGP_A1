package com.nyp.scaffoldingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.annotation.DrawableRes
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.ViewModel
import com.nyp.scaffoldingapp.ui.pages.*
import com.nyp.scaffoldingapp.ui.theme.ScaffoldingTheme
import com.nyp.scaffoldingapp.ui.user.UserScreen
import com.nyp.scaffoldingapp.ui.user.UserViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nyp.scaffoldingapp.data.UiState
import com.nyp.scaffoldingapp.data.User
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween

/**
 * The four bottom tabs. An enum keeps the list in one place — add a tab here
 * and the navigation bar updates itself.
 */
enum class Tab(val label: String, @DrawableRes val icon: Int) {
    PAGE1("Page 1", R.drawable.ic_home),
    PAGE2("Page 2", R.drawable.ic_email),
    PAGE3("Page 3", R.drawable.ic_list),
    PAGE4("Page 4", R.drawable.ic_star),
    PAGE5("Page 5", R.drawable.ic_star)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScaffoldingTheme {
                AppScaffold()
            }
        }
    }
}

@Composable
fun AppScaffold() {
    val userViewModel: UserViewModel = viewModel()
    val state by userViewModel.state.collectAsState()

    var selectedTab by rememberSaveable {
        mutableStateOf(Tab.PAGE1)
    }

    var loggedInUser by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    var pageHistory by rememberSaveable {
        mutableStateOf(listOf<Tab>())
    }

    fun navigateTo(tab: Tab) {
        if (tab != selectedTab) {
            pageHistory = pageHistory + selectedTab
            selectedTab = tab
        }
    }

    BackHandler(
        enabled = pageHistory.isNotEmpty()
    ) {
        selectedTab = pageHistory.last()
        pageHistory = pageHistory.dropLast(1)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF80C8E0))
    ) {
        Scaffold(
            bottomBar = {
                if (selectedTab != Tab.PAGE1) {
                    NavigationBar {
                        Tab.entries
                            .filter { it != Tab.PAGE1 }
                            .forEach { tab ->

                                NavigationBarItem(
                                    selected = selectedTab == tab,
                                    onClick = {
                                        navigateTo(tab)
                                    },
                                    icon = {
                                        Icon(
                                            painter = painterResource(tab.icon),
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = {
                                        Text(tab.label)
                                    }
                                )
                            }
                    }
                }
            }
        ) { padding ->

            Box(
                Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {

                AnimatedContent(
                    targetState = selectedTab,
                    transitionSpec = {

                        if (targetState.ordinal > initialState.ordinal) {

                            // Moving to a higher page number
                            slideInHorizontally(
                                animationSpec = tween(400),
                                initialOffsetX = { fullWidth -> fullWidth }
                            ) togetherWith slideOutHorizontally(
                                animationSpec = tween(400),
                                targetOffsetX = { fullWidth -> -fullWidth }
                            )

                        } else {

                            // Moving to a lower page number
                            slideInHorizontally(
                                animationSpec = tween(400),
                                initialOffsetX = { fullWidth -> -fullWidth }
                            ) togetherWith slideOutHorizontally(
                                animationSpec = tween(400),
                                targetOffsetX = { fullWidth -> fullWidth }
                            )
                        }
                    },
                    label = "Page Transition"
                ) { targetTab ->

                    when (targetTab) {

                        // PAGE 1
                        Tab.PAGE1 -> {
                            when (val current = state) {

                                is UiState.Loading -> {
                                    CircularProgressIndicator()
                                }

                                is UiState.Ready -> {
                                    Page1(
                                        user = current.users,
                                        userViewModel = userViewModel,
                                        onLoginSuccess = { selectedUser ->
                                            loggedInUser = selectedUser.id
                                            navigateTo(Tab.PAGE2)
                                        }
                                    )
                                }

                                is UiState.Failed -> {
                                    Column {
                                        Text("Error: ${current.message}")

                                        Button(
                                            onClick = {
                                                userViewModel.load()
                                            }
                                        ) {
                                            Text("Try Again")
                                        }
                                    }
                                }
                            }
                        }

                        // PAGE 2
                        Tab.PAGE2 -> {
                            when (val current = state) {

                                is UiState.Loading -> {
                                    CircularProgressIndicator()
                                }

                                is UiState.Ready -> {
                                    val user = current.users.find {
                                        it.id == loggedInUser
                                    }

                                    if (user != null) {
                                        Page2(user = user)
                                    } else {
                                        Text("No user logged in yet.")
                                    }
                                }

                                is UiState.Failed -> {
                                    Text("Error: ${current.message}")
                                }
                            }
                        }

                        // PAGE 3
                        Tab.PAGE3 -> {
                            when (val current = state) {

                                is UiState.Loading -> {
                                    CircularProgressIndicator()
                                }

                                is UiState.Ready -> {
                                    val user = current.users.find {
                                        it.id == loggedInUser
                                    }

                                    if (user != null) {
                                        Page3(
                                            user = user,
                                            otherUsers = current.users.filter {
                                                it.id != user.id
                                            }
                                        )
                                    } else {
                                        Text("No user logged in yet.")
                                    }
                                }

                                is UiState.Failed -> {
                                    Text("Error: ${current.message}")
                                }
                            }
                        }

                        // PAGE 4
                        Tab.PAGE4 -> {
                            when (val current = state) {

                                is UiState.Loading -> {
                                    CircularProgressIndicator()
                                }

                                is UiState.Ready -> {
                                    val user = current.users.find {
                                        it.id == loggedInUser
                                    }

                                    if (user != null) {
                                        Page4(
                                            user = user,
                                            otherUsers = current.users
                                        )
                                    } else {
                                        Text("No user logged in yet.")
                                    }
                                }

                                is UiState.Failed -> {
                                    Text("Error: ${current.message}")
                                }
                            }
                        }

                        // PAGE 5
                        Tab.PAGE5 -> {
                            Page5()
                        }
                    }
                }
            }
        }
    }
}

