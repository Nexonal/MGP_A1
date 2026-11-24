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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.size
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
@Preview
fun Page2(modifier: Modifier = Modifier) {

    var ShowLessonPage by remember { mutableStateOf(false)}
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(
                    Color.Gray,
                    RoundedCornerShape(50)
                )
        )
        Spacer(modifier = Modifier.height(20.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            repeat(20) { index ->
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
                                Button(onClick = {
                                    ShowLessonPage = true
                                }) {
                                    Text("Button 1")
                                }

                                Button(onClick = {
                                    ShowLessonPage = true
                                }) {
                                    Text("Button 3")
                                }
                            }
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Button(onClick = {
                                    ShowLessonPage = true
                                }) {
                                    Text("Button 2")
                                }
                            }
                        } else {
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Button(onClick = {
                                    ShowLessonPage = true
                                }) {
                                    Text("Button 2")
                                }
                            }
                            // RIGHT: Button 1 (top) and Button 3 (bottom)
                            Column(
                                modifier = Modifier.fillMaxHeight(),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Button(onClick = {
                                    ShowLessonPage = true
                                }) {
                                    Text("Button 1")
                                }
                                Button(onClick = { ShowLessonPage = true }){

                                }
                            }
                        }
                    }
                }
            }
        }
        if (ShowLessonPage) {
            LessonPopUp(

                onClose = { ShowLessonPage = false }
            )
        }
    }
}


@Composable
fun LessonPopUp(

    onClose: () -> Unit
) {


    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .size(400.dp)
                .background(color = Color.LightGray)
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ){
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {


                // Button inside/below to close the box
                Button(onClick = onClose) {
                    Text("Close")
                }
            }
        }
    }
}
