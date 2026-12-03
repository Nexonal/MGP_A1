package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.nyp.scaffoldingapp.data.User
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

/**
 * Page 4 — the game launcher.
 *
 * The button is deliberately NOT wired up. Connecting it to a LibGDX
 * Activity is Assignment 2, and it is taught in the Week 9 session:
 *
 *   - launching an Activity for a result
 *   - passing a value back, and what happens when there isn't one
 *   - the lifecycle trap that leaks on the second launch
 *
 * See the Week 9 slides. Do not guess at it from here.
 */
@Composable
fun Page4(user: User, otherUsers: List<User>, modifier: Modifier = Modifier) {

    val allPlayers = otherUsers.distinctBy { it.id }
    val rankedUsers = allPlayers.sortedByDescending { it.experience }

    val userIndex = rankedUsers.indexOfFirst { it.id == user.id }
    val userRank = if (userIndex >= 0) userIndex + 1 else null

    var isLoading by remember {
        mutableStateOf(true)
    }

    LaunchedEffect(isLoading) {
        if (isLoading) {

            // Simulate loading
            delay(2000.milliseconds)

            // Finish loading
            isLoading = false
        }
    }

    if (isLoading) {
        LoadingScreen()
    }
    else{
        Column(
            modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .width(400.dp)
                    .height(150.dp)
                    .background(
                        Color.LightGray,
                        RoundedCornerShape(20.dp)
                    )
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            )
            {
                Row(

                )
                {
                    Text(
                        text = "#$userRank",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(Modifier.width(50.dp))

                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(Modifier.width(50.dp))

                    Text(
                        text = user.experience.toString(),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            Box(
                modifier = Modifier
                    .width(400.dp)
                    .height(500.dp)
                    .background(
                        Color.DarkGray
                    ),
                contentAlignment = Alignment.Center // Centers the Column inside the Box
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(450.dp)
                                .background(
                                    Color.LightGray,
                                    RoundedCornerShape(20.dp)
                                )
                                .padding(16.dp)
                        ) {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                itemsIndexed(items = rankedUsers) { index, allPlayers ->
                                    val rank = index + 1
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(64.dp)
                                            .background(
                                                Color.White,
                                                RoundedCornerShape(12.dp)
                                            )
                                            .padding(10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "#$rank : ${allPlayers.name}",
                                                style = MaterialTheme.typography.titleMedium
                                            )

                                            Spacer(Modifier.width(50.dp))

                                            Text(
                                                text = allPlayers.experience.toString(),
                                                style = MaterialTheme.typography.titleMedium
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

