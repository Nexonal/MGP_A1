
package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import com.nyp.scaffoldingapp.R
import com.nyp.scaffoldingapp.data.GlobalVariables

@Composable
@Preview
fun Page5(modifier: Modifier = Modifier) {

    // Controls when the shop cards become visible
    var shopVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        shopVisible = true
    }

    // Animate the credit counter
    val animatedCredits by animateIntAsState(
        targetValue = GlobalVariables.creditsGlobal,
        animationSpec = tween(durationMillis = 500),
        label = "Credit Counter"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Color(0xFF172B45),
                    RoundedCornerShape(10.dp)
                )
        ) {

            // Shop title
            Text(
                text = "SHOP",
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 10.dp),
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            // Animated credit counter
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🪙",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = animatedCredits.toString(),
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color(0xFFFFD45C)
                )
            }

            // Scrollable shop items
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .padding(top = 65.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                ShopItem(
                    image = R.drawable.pile_of_coins,
                    title = "Pile of Coins",
                    description = "Get extra credits!",
                    price = 50,
                    index = 0,
                    visible = shopVisible
                )

                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Ice Streak",
                    description = "Create a trail of ice.",
                    price = 50,
                    index = 1,
                    visible = shopVisible
                )

                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Freeze Lesson",
                    description = "Freeze your enemies.",
                    price = 50,
                    index = 2,
                    visible = shopVisible
                )

                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Premium",
                    description = "A stronger freeze ability.",
                    price = 100,
                    index = 3,
                    visible = shopVisible
                )

                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Boost",
                    description = "Release a powerful ice blast.",
                    price = 150,
                    index = 4,
                    visible = shopVisible
                )

                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Day Streak Shield",
                    description = "Protect yourself from attacks.",
                    price = 200,
                    index = 5,
                    visible = shopVisible
                )

                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "2x Lesson 3-days",
                    description = "Freeze everything around you.",
                    price = 300,
                    index = 6,
                    visible = shopVisible
                )
            }
        }
    }
}

@Composable
fun ShopItem(
    image: Int,
    title: String,
    description: String,
    price: Int,
    index: Int,
    visible: Boolean
) {

    // Staggered entrance animation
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

        Row(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(120.dp)
                .padding(bottom = 10.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF294866))
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Item image
            Image(
                painter = painterResource(id = image),
                contentDescription = title,
                modifier = Modifier
                    .size(95.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Item information
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.LightGray
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "$price Credits",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color(0xFFFFD45C)
                )

                Spacer(modifier = Modifier.height(5.dp))

                // Button press animation
                val interactionSource = remember {
                    MutableInteractionSource()
                }

                val isPressed by interactionSource.collectIsPressedAsState()

                val buttonScale by animateFloatAsState(
                    targetValue = if (isPressed) 0.93f else 1f,
                    animationSpec = tween(durationMillis = 100),
                    label = "Button Scale"
                )

                Button(
                    onClick = {
                        if (GlobalVariables.creditsGlobal >= price) {
                            GlobalVariables.creditsGlobal -= price
                        }
                    },
                    enabled = GlobalVariables.creditsGlobal >= price,
                    interactionSource = interactionSource,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(38.dp)
                        .graphicsLayer {
                            scaleX = buttonScale
                            scaleY = buttonScale
                        },
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = if (GlobalVariables.creditsGlobal >= price)
                            "BUY"
                        else
                            "NOT ENOUGH CREDITS"
                    )
                }
            }
        }
    }
}
