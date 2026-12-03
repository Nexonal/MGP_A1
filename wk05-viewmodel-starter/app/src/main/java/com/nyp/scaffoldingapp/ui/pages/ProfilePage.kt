package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.text.style.TextAlign
import com.nyp.scaffoldingapp.data.User
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import com.nyp.scaffoldingapp.R
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.foundation.clickable


@Composable

fun Page3(user: User, otherUsers: List<User>,modifier: Modifier = Modifier) {
    val number = user.Streak
    val experience = user.experience
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color.Gray),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Profile Image
                Image(
                    painter = painterResource(R.drawable.cartoon_profile),
                    contentDescription = "Profile Picture",
                    modifier = Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                )

                Spacer(modifier = Modifier.width(16.dp))

                // User Details
                Column {

                    Text(
                        textAlign = TextAlign.Right,
                        text = user.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.Black
                    )

                    Text(
                        textAlign = TextAlign.Right,
                        text = user.country,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black
                    )

                    Text(
                        textAlign = TextAlign.Right,
                        text = user.date_joined,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        //Friends List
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
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    otherUsers.take(4).forEach { friend ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .background(
                                    Color.White,
                                    RoundedCornerShape(12.dp)
                                )
                                .padding(10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = friend.name,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }



            // Streaks / XP / Langauges Learnt
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(450.dp)
                    .background(
                        Color.DarkGray,
                        RoundedCornerShape(20.dp)
                    ),
                contentAlignment = Alignment.Center // Centers the Column inside the Box
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = number.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White // Changed from Black so it's readable on DarkGray
                    )
                    Spacer(modifier = Modifier.height(100.dp))
                    Text(
                        text = experience.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(100.dp))

                    var showAllLanguages by remember { mutableStateOf(false) }

                    val languages = user.languagelist
                    val displayedLanguages = if (showAllLanguages) {
                        languages
                    } else {
                        languages.take(2)
                    }


                    //flags and lanaguges
                    Text(
                        text = "Languages Learnt",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        displayedLanguages.chunked(2).forEach { languageRow ->

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(15.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                languageRow.forEach { language ->

                                    Image(
                                        painter = painterResource(
                                            getLanguageFlag(language.languageName)
                                        ),
                                        contentDescription = language.languageName,
                                        modifier = Modifier
                                            .size(45.dp)
                                            .clip(CircleShape)
                                    )
                                }
                            }
                        }

                        // More / Less button
                        if (languages.size > 2) {
                            Text(
                                text = if (showAllLanguages) "Show Less ▲" else "+ More ▼",
                                color = Color.White,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.clickable {
                                    showAllLanguages = !showAllLanguages
                                }
                            )
                        }
                    }

                }
            }
        }
    }
}

fun getLanguageFlag(language: String): Int {
    return when (language.lowercase()) {
        "english" -> R.drawable.united_kingdom_flag
        "mandarin" -> R.drawable.china_flag
        "japanese" -> R.drawable.japan_flag
        "Korean" -> R.drawable.southkorea_flag
        "German" -> R.drawable.germany_flag
        "French" -> R.drawable.france_flag
        "Spanish" -> R.drawable.spain_flag
        "Malay" -> R.drawable.malaysia_flag
        "Hindi" -> R.drawable.india_flag
        else -> R.drawable.united_nation_flag
    }
}







