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


    // rememberSaveable, not remember: the selected tab must survive a rotation.
    var selectedTab by rememberSaveable {
        mutableStateOf(Tab.PAGE1)
    }
    var loggedInUser by remember {
        mutableStateOf<User?>(null)
    }
    var pageHistory by remember {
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







    Scaffold(
        bottomBar = {
            NavigationBar {
                Tab.entries.filter { it != Tab.PAGE1 }.forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = {navigateTo(tab)},
                        icon = {

                            Icon(
                                painter = painterResource(tab.icon),
                                contentDescription = tab.label
                            )
                        },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding ->
        // Use the padding Scaffold gives you, or your content hides behind
        // the navigation bar.
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (selectedTab) {
                Tab.PAGE1 -> {

                    when (val current = state) {

                        is UiState.Loading -> {
                            CircularProgressIndicator()
                        }

                        is UiState.Ready -> {
                            Page1(    user = current.users,
                                userViewModel = userViewModel,
                                onLoginSuccess = { selectedUser ->
                                    loggedInUser = selectedUser
                                    navigateTo(Tab.PAGE2)
                                })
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
                Tab.PAGE2 -> {
                    if (loggedInUser != null) {
                        Page2(user = loggedInUser!!)
                    } else {
                        Text("No user logged in yet.")
                    }

                }
                Tab.PAGE3 -> {
                    when (val current = state) {
                        is UiState.Loading -> {
                            CircularProgressIndicator()
                        }

                        is UiState.Ready -> {
                            loggedInUser?.let { user ->
                                Page3(
                                    user = user,
                                    otherUsers = current.users.filter {
                                        it.id != user.id
                                    }
                                )
                            } ?: Text("No user logged in yet.")
                        }

                        is UiState.Failed -> {
                            Text("Error: ${current.message}")
                        }
                    }
                }


                Tab.PAGE4 -> {when (val current = state) {
                    is UiState.Loading -> {
                        CircularProgressIndicator()
                    }

                    is UiState.Ready -> {
                        loggedInUser?.let { user ->
                            Page4(
                                user = user,
                                otherUsers = current.users

                            )
                        } ?: Text("No user logged in yet.")
                    }

                    is UiState.Failed -> {
                        Text("Error: ${current.message}")
                    }
                }
                }

                Tab.PAGE5 -> Page5()
            }
        }
    }
}
