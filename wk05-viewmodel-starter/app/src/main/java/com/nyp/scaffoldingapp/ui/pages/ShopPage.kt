package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.nyp.scaffoldingapp.R
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.nyp.scaffoldingapp.data.GlobalVariables
import androidx.activity.compose.BackHandler

@Composable
@Preview
fun Page5(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        // Parent Box: stacks its children and sets the 200.dp card height
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Color.Gray,
                        RoundedCornerShape(5)
                    )
            )
            Text(
                text = "Shop",
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 10.dp),
                style = MaterialTheme.typography.headlineMedium,
                color = Color.Black
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .padding(top = 65.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // Top Box
                ShopItem(
                    image = R.drawable.pile_of_coins,
                    title = "Pile of Coins"
                )

                // Middle Box
                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Ice Streak"
                )

                // Bottom Box
                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Freeze"
                )

                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Freeze"
                )
                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Freeze"
                )
                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Freeze"
                )
                ShopItem(
                    image = R.drawable.ice_cube_streak_freeze,
                    title = "Freeze"
                )

            }
        }


        }
    }

@Composable
fun ShopItem(image: Int, title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .height(120.dp)
            .padding(bottom = 10.dp)
            .background(Color.DarkGray, RoundedCornerShape(5.dp))
    ) {

        // Image on the left
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.3f)
                .background(Color.LightGray, RoundedCornerShape(5.dp))
        ) {
            Image(
                painter = painterResource(id = image),
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        // Text and button on the right
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(10.dp)
        ) {
            Text(
                text = title,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(5.dp))

            Button(
                onClick = {
                    // Button action here
                    GlobalVariables.creditsGlobal -= 50
                }
            ) {
                Text("View More")
            }
        }
    }


}
