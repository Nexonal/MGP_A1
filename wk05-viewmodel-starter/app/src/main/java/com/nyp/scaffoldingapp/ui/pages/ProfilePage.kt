
package com.nyp.scaffoldingapp.ui.pages

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nyp.scaffoldingapp.R
import com.nyp.scaffoldingapp.data.User
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds


@Composable
fun Page3(
    user: User,
    otherUsers: List<User>,
    modifier: Modifier = Modifier
) {

    val number = user.Streak
    val experience = user.experience

    // Animation states
    var profileVisible by remember {
        mutableStateOf(false)
    }

    var bottomBoxesVisible by remember {
        mutableStateOf(false)
    }

    // Animation sequence
    LaunchedEffect(Unit) {
        // Show profile first
        profileVisible = true
        // Wait before showing bottom boxes
        delay(400.milliseconds)
        bottomBoxesVisible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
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

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // PROFILE CARD
        AnimatedVisibility(
            visible = profileVisible,
            enter = fadeIn(
                animationSpec = tween(800)
            ) + slideInVertically(
                initialOffsetY = { 60 },
                animationSpec = tween(800)
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF4FACFE),
                                Color(0xFF4568DC),
                                Color(0xFF6A5AE0)
                            )
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ),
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
                        painter = painterResource(
                            R.drawable.cartoon_profile
                        ),
                        contentDescription = "Profile Picture",
                        modifier = Modifier
                            .size(150.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .padding(4.dp)
                            .clip(CircleShape)
                    )
                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )
                    // User Details
                    Column(
                        horizontalAlignment = Alignment.End
                    ) {

                        Text(
                            text = user.name,
                            textAlign = TextAlign.Right,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )
                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )
                        Text(
                            text = "📍 ${user.country}",
                            textAlign = TextAlign.Right,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White
                        )
                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )
                        Text(
                            text = "📅 Joined ${user.date_joined}",
                            textAlign = TextAlign.Right,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White
                        )
                    }
                }
            }
        }
        Spacer(
            modifier = Modifier.height(15.dp)
        )
        // FRIENDS AND STATISTICS
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // FRIENDS BOX
            AnimatedVisibility(
                visible = bottomBoxesVisible,
                modifier = Modifier.weight(1f),
                enter = fadeIn(
                    animationSpec = tween(900)
                ) + slideInVertically(
                    initialOffsetY = { it },
                    animationSpec = tween(900)
                )
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(450.dp)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF43CEA2),
                                    Color(0xFF185A9D)
                                )
                            ),
                            shape = RoundedCornerShape(20.dp)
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
            }
            // STREAK / XP / LANGUAGES BOX
            AnimatedVisibility(
                visible = bottomBoxesVisible,
                modifier = Modifier.weight(1f),
                enter = fadeIn(
                    animationSpec = tween(900)
                ) + slideInVertically(
                    initialOffsetY = { it },
                    animationSpec = tween(900)
                )
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(450.dp)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF667EEA),
                                    Color(0xFF764BA2)
                                )
                            ),
                            shape = RoundedCornerShape(20.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        // Streak
                        Text(
                            text = "Streak: " + number,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )

                        Spacer(
                            modifier = Modifier.height(100.dp)
                        )
                        // Experience
                        Text(
                            text = "EXP: " + experience,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )
                        Spacer(
                            modifier = Modifier.height(100.dp)
                        )
                        // Languages
                        var showAllLanguages by remember {
                            mutableStateOf(false)
                        }
                        val languages = user.languagelist
                        val displayedLanguages =
                            if (showAllLanguages) {
                                languages
                            } else {
                                languages.take(2)
                            }
                        Text(
                            text = "Languages Learnt",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Spacer(
                            modifier = Modifier.height(15.dp)
                        )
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
                                    text = if (showAllLanguages) {
                                        "Show Less ▲"
                                    } else {
                                        "+ More ▼"
                                    },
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
}

// LANGUAGE FLAGS
fun getLanguageFlag(language: String): Int {

    return when (language.lowercase()) {

        "english" -> R.drawable.united_kingdom_flag
        "mandarin" -> R.drawable.china_flag
        "japanese" -> R.drawable.japan_flag
        "korean" -> R.drawable.southkorea_flag
        "german" -> R.drawable.germany_flag
        "french" -> R.drawable.france_flag
        "spanish" -> R.drawable.spain_flag
        "malay" -> R.drawable.malaysia_flag
        "hindi" -> R.drawable.india_flag

        else -> R.drawable.united_nation_flag
    }
}
