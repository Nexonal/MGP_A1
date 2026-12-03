package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.tween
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.nyp.scaffoldingapp.data.User
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun Page4(user: User, otherUsers: List<User>, modifier: Modifier = Modifier) {

    val allPlayers = otherUsers.distinctBy { it.id }
    val rankedUsers = allPlayers.sortedByDescending { it.experience }

    val userIndex = rankedUsers.indexOfFirst { it.id == user.id }
    val userRank = if (userIndex >= 0) userIndex + 1 else null

    // Controls when the shop cards become visible
    var LBVisible by remember {
        mutableStateOf(false)
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    LaunchedEffect(isLoading) {
        if (isLoading) {

            // Simulate loading
            delay(1500.milliseconds)

            // Finish loading
            isLoading = false
        }
        else
        //load LB
        LBVisible = true
    }

    if (isLoading) {
        LoadingScreen()
    }
    else{
        Box(modifier = Modifier
            .fillMaxSize()
//            .alpha(backgroundAlpha)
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
        {
            Column(
                modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally

            ) {
                Box(
                    modifier = Modifier
                        .width(400.dp)
                        .height(150.dp)
                        .background(
                            Color.LightGray,
                            RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                )
                {
                    Box(
                    modifier = Modifier
                        .width(400.dp)
                        .height(150.dp)
                        .padding(10.dp)
                        .background(
                            Color.White,
                            RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                    ){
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
                }

                Spacer(Modifier.height(25.dp))

                Box(
                    modifier = Modifier
                        .width(400.dp)
                        .height(500.dp)
                        .background(
                            Color(0xFF172B45),
                            RoundedCornerShape(20.dp)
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
                                    .width(400.dp)
                                    .height(500.dp)
                                    .padding(25.dp)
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
                                        LeaderBoardData(
                                            rank =  index + 1,
                                            player = allPlayers,
                                            index = index,
                                            visible = LBVisible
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


@Composable
fun LeaderBoardData(
    rank: Int,
    player: User,
    index: Int,
    visible: Boolean
){
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(
            animationSpec = tween(
                durationMillis = 500,
                delayMillis = index * 120
            )
        ) + slideInVertically(
            initialOffsetY = { fullHeight -> fullHeight / 2 },
            animationSpec = tween(
                durationMillis = 500,
                delayMillis = index * 120
            )
        )
    ) {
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
                    text = "#$rank : ${player.name}",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.width(50.dp))

                Text(
                    text = player.experience.toString(),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }

}

