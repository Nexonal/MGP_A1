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

            //Top Box
            Box(
                modifier = Modifier
                    .padding(top = 15.dp)
                    .fillMaxWidth(0.8f)
                    .fillMaxHeight(0.3f)
                    .align(Alignment.TopCenter)
                    .background(Color.DarkGray, RoundedCornerShape(5.dp))
            ) {
                // Smaller box on the left
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.3f)
                        .background(Color.LightGray, RoundedCornerShape(5.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.pile_of_coins),
                        contentDescription = "Coins",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "Pile of Coins",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Button(
                        onClick = {
                            // Button action here
                        }
                    ) {
                        Text("View More")
                    }
                }
            }

            //Middle Box
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .fillMaxHeight(0.3f)
                    .align(Alignment.Center)
                    .background(Color.DarkGray, RoundedCornerShape(5.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.3f)
                        .background(Color.LightGray, RoundedCornerShape(5.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ice_cube_streak_freeze),
                        contentDescription = "Ice",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "Pile of Coins",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Button(
                        onClick = {
                            // Button action here
                        }
                    ) {
                        Text("View More")
                    }
                }
            }

            //Bottom Box
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .fillMaxHeight(0.3f)
                    .align(Alignment.BottomCenter)
                    .background(Color.DarkGray, RoundedCornerShape(5.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.3f)
                        .background(Color.LightGray, RoundedCornerShape(5.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ice_cube_streak_freeze),
                        contentDescription = "Ice",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(10.dp)
                ) {
                    Text(
                        text = "Pile of Coins",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Button(
                        onClick = {
                            // Button action here
                        }
                    ) {
                        Text("View More")
                    }
                }
            }
        }
    }
}