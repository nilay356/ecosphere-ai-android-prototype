package com.example.ecosphereai.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ScanScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 16.dp, end = 16.dp, top = 60.dp, bottom = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text(
            text = "📸 Scan Waste",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4ADE80)
        )

        Text(
            text = "Point your camera at any waste item",
            fontSize = 13.sp,
            color = Color(0xFF94A3B8)
        )

        Button(
            onClick = { },
            modifier = Modifier.size(160.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4ADE80)),
            shape = RoundedCornerShape(50)
        ) {
            Text(
                text = "📷\nOpen",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Text(
            text = "Recent Scans",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Text(
            text = "No scans yet",
            fontSize = 13.sp,
            color = Color(0xFF94A3B8)
        )
    }
}