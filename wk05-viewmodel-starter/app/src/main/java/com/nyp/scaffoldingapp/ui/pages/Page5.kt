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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.ui.unit.Dp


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

            Box(
                modifier = Modifier
                    .padding(top = 15.dp)
                    .fillMaxWidth(0.8f)
                    .fillMaxHeight(0.3f)
                    .align(Alignment.TopCenter)
                    .background(Color.DarkGray,RoundedCornerShape(5))
            )

            Box(
                modifier = Modifier
                    //.padding(top = .dp)
                    .fillMaxWidth(0.8f)
                    .fillMaxHeight(0.3f)
                    .align(Alignment.Center)
                    .background(Color.DarkGray,RoundedCornerShape(5))
            )
            Box(
                modifier = Modifier
                    //.padding(top = .dp)
                    .fillMaxWidth(0.8f)
                    .fillMaxHeight(0.3f)
                    .align(Alignment.BottomCenter)
                    .background(Color.DarkGray,RoundedCornerShape(5))
            )

        }
    }
}