package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.LaunchedEffect
import com.nyp.scaffoldingapp.data.User
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.ui.res.painterResource
import com.nyp.scaffoldingapp.R
import com.nyp.scaffoldingapp.data.GlobalVariables
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.core.tween
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.findRootCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.lerp

@Composable
fun Page2(
    user: User,
    modifier: Modifier = Modifier
) {
    var isPageReady by remember(user.id) {
        mutableStateOf(false)
    }

    // Prepare the page
    LaunchedEffect(user.id, user.Credits) {
        isPageReady = false

        GlobalVariables.initializeCredits(
            userId = user.id,
            apiCredits = user.Credits
        )

        isPageReady = true
    }

    if (isPageReady) {
        Page2Content(
            user = user,
            modifier = modifier
        )
    } else {
        Page2Skeleton()
    }
}

@Composable
fun rememberIsOnScreen(): Pair<Modifier, Boolean> {
    var isVisible by remember { mutableStateOf(false) }

    val modifier = Modifier.onGloballyPositioned { coordinates ->
        val bounds = coordinates.boundsInWindow()
        val screenHeight = coordinates.findRootCoordinates()
            .size.height.toFloat()

        isVisible = bounds.bottom > 0 && bounds.top < screenHeight
    }

    return modifier to isVisible
}
@Composable
fun AnimatedScrollButton(
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(isVisible) {
        if (isVisible) {
            // Wait briefly before animating
            kotlinx.coroutines.delay(100.milliseconds)
        }
    }

    val alpha by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500),
        label = "ButtonAlpha"
    )

    val scale by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (isVisible) 1f else 0.5f,
        animationSpec = tween(500),
        label = "ButtonScale"
    )

    Button(
        onClick = onClick,
        enabled = isVisible,
        modifier = Modifier
            .onGloballyPositioned { coordinates ->
                val bounds = coordinates.boundsInWindow()
                val screenHeight = coordinates.findRootCoordinates()
                    .size.height.toFloat()

                isVisible = bounds.bottom > 0 && bounds.top < screenHeight
            }
            .graphicsLayer {
                this.alpha = alpha
                scaleX = scale
                scaleY = scale
            },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        )
    ) {
        content()
    }
}

// ACTUAL PAGE CONTENT
@Composable
fun Page2Content(
    user: User,
    modifier: Modifier = Modifier
) {
    val streak = user.Streak
    val listState = rememberLazyListState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // HEADER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    Color.Gray,
                    RoundedCornerShape(
                        topStart = 20.dp,
                        topEnd = 20.dp,
                        bottomStart = 0.dp,
                        bottomEnd = 0.dp
                    )
                ),
            contentAlignment = Alignment.Center
        ) {

            Row(
                modifier = Modifier.padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(40.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Credits
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.coin_cartoon),
                        contentDescription = "Credits",
                        modifier = Modifier.size(50.dp)
                    )

                    Text(
                        text = GlobalVariables.creditsGlobal.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.Black
                    )
                }

                // Streak
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.fire_cartoon),
                        contentDescription = "Streak",
                        modifier = Modifier.size(50.dp)
                    )

                    Text(
                        text = streak.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.Black
                    )
                }

                // Progress
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.balloon_cartoon),
                        contentDescription = "Progress",
                        modifier = Modifier.size(50.dp)
                    )

                    Text(
                        text = "5/5",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.Black
                    )
                }
            }
        }

        // Scroll to bottom when the list first appears
        LaunchedEffect(Unit) {
            listState.animateScrollToItem(19)
        }

        // MAIN LIST
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            state = listState,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            items(20) { index ->
                val progress = index / 19f
                val nextProgress = (index + 1).coerceAtMost(19) / 19f

                val startColor = lerp(
                    Color(0xFF071638), // Dark blue
                    Color(0xFF87CEEB), // Sky blue
                    progress
                )

                val endColor = lerp(
                    Color(0xFF071638),
                    Color(0xFF87CEEB),
                    nextProgress
                )



                val isItemVisible by remember {
                    derivedStateOf {
                        listState.layoutInfo.visibleItemsInfo.any {
                            it.index == index
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    startColor,
                                    endColor
                                )
                            )
                        )

                ) {

                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        if (index % 2 == 0) {

                            // BUTTON 1 AND BUTTON 3 ON THE LEFT
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {

                                // BUTTON 1
                                AnimatedScrollButton(
                                    onClick = {
                                        println("Button 1 clicked")
                                    }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 1 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 1")
                                    }
                                }

                                // BUTTON 3
                                AnimatedScrollButton(
                                    onClick = {
                                        println("Button 3 clicked")
                                    }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 3 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 3")
                                    }
                                }
                            }

                            // BUTTON 2 ON THE RIGHT
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.Center
                            ) {
                                AnimatedScrollButton(
                                    onClick = {
                                        println("Button 2 clicked")
                                    }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 2 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 2")
                                    }
                                }
                            }

                        } else {

                            // BUTTON 2 ON THE LEFT
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.Center
                            ) {
                                AnimatedScrollButton(
                                    onClick = {
                                        println("Button 2 clicked")
                                    }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 2 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 2")
                                    }
                                }
                            }

                            // BUTTON 1 AND BUTTON 3 ON THE RIGHT
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {

                                // BUTTON 1
                                AnimatedScrollButton(
                                    onClick = {
                                        println("Button 1 clicked")
                                    }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 1 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 1")
                                    }
                                }

                                // BUTTON 3
                                AnimatedScrollButton(
                                    onClick = {
                                        println("Button 3 clicked")
                                    }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 3 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 3")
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
fun Page2Skeleton() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Header skeleton
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(Color.LightGray),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Credits placeholder
            Box(
                modifier = Modifier
                    .size(width = 80.dp, height = 35.dp)
                    .background(Color.Gray, RoundedCornerShape(10.dp))
            )

            // Streak placeholder
            Box(
                modifier = Modifier
                    .size(width = 80.dp, height = 35.dp)
                    .background(Color.Gray, RoundedCornerShape(10.dp))
            )

            // Progress placeholder
            Box(
                modifier = Modifier
                    .size(width = 80.dp, height = 35.dp)
                    .background(Color.Gray, RoundedCornerShape(10.dp))
            )
        }

        // List skeleton
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            items(20) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(Color.LightGray),
                    contentAlignment = Alignment.Center
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column(
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            SkeletonButton()
                            SkeletonButton()
                        }

                        Column(
                            verticalArrangement = Arrangement.Center
                        ) {
                            SkeletonButton()
                        }

                    }
                }
            }
        }
    }
}

@Composable
fun SkeletonButton() {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(
                Color.Gray,
                RoundedCornerShape(12.dp)
            )
            .padding(10.dp)
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .background(
                    Color.DarkGray,
                    RoundedCornerShape(8.dp)
                )
        )

        Spacer(modifier = Modifier.padding(5.dp))

        Box(
            modifier = Modifier
                .size(width = 60.dp, height = 15.dp)
                .background(
                    Color.DarkGray,
                    RoundedCornerShape(5.dp)
                )
        )
    }
}
