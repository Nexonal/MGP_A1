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


@Composable
//@Preview
fun Page2(user: User,modifier: Modifier = Modifier) {
    val credits = user.Credits
    val streak = user.Streak
    val listState = rememberLazyListState()



    Column(
        modifier = Modifier
            .fillMaxSize()
//            .verticalScroll(rememberScrollState())
            .padding(top = 5.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    Color.Gray,
                    RoundedCornerShape(                topStart = 20.dp,
                        topEnd = 20.dp,
                        bottomStart = 0.dp,
                        bottomEnd = 0.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Row(
//                modifier = Modifier.padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(60.dp)
            ) {
                Text(
                    text = credits.toString(),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black
                )

                Text(
                    text = streak.toString(),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black
                )
                Text(
                    text = "5/5",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black

                )

            }
        }



//        Spacer(modifier = Modifier.height(20.dp))
        LaunchedEffect(Unit) {
            listState.animateScrollToItem(19)
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
                 state = listState,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            items(20) { index ->
                val darkness = 40 + (index * 7)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .background(
                            Color(
                                red = darkness.coerceAtMost(255) / 255f,
                                green = darkness.coerceAtMost(255) / 255f,
                                blue = darkness.coerceAtMost(255) / 255f
                            )
                        )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        if (index % 2 == 0) {
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Button(
                                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                                    onClick = {
                                        println("Button 1 clicked")
                                    }
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 1 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 1")
                                    }
                                }

                                Button(
                                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                                    onClick = {
                                        println("Button 3 clicked")
                                    }
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 3 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 3")
                                    }
                                }
                            }

                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Button(
                                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                                    onClick = {
                                        println("Button 2 clicked")
                                    }
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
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
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Button(
                                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                                    onClick = {
                                        println("Button 2 clicked")
                                    }
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 2 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 2")
                                    }
                                }
                            }

                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Button(
                                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                                    onClick = {
                                        println("Button 1 clicked")
                                    }
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Image(
                                            painter = painterResource(R.drawable.cartoon_cloud),
                                            contentDescription = "Button 1 Image",
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Text("Button 1")
                                    }
                                }

                                Button(
                                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                                    onClick = {
                                        println("Button 3 clicked")
                                    }
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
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
