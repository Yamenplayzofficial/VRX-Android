package com.vrx.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VRXHome()
        }
    }
}

@Composable
fun VRXHome() {
    var selected by remember { mutableStateOf("Home") }

    val background = Color(0xFF080B12)
    val panel = Color(0xFF171D2A)
    val blue = Color(0xFF397BFF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(24.dp)
    ) {
        Text("VRX", color = Color.White, fontSize = 34.sp)
        Text("Virtual Reality Experience", color = Color.LightGray)

        Spacer(Modifier.height(28.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            listOf("Home", "Games", "Worlds", "Meta").forEach {
                Button(onClick = { selected = it }) {
                    Text(it)
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(panel, RoundedCornerShape(28.dp))
                .padding(24.dp)
        ) {
            Column {
                Text(
                    selected,
                    color = Color.White,
                    fontSize = 28.sp
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "Welcome to your VRX experience",
                    color = Color.LightGray
                )

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = blue
                    )
                ) {
                    Text("Enter VR Mode")
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            "VRX SYSTEM READY",
            color = Color(0xFF55DDAA),
            fontSize = 13.sp
        )
    }
}
