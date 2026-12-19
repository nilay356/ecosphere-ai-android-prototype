package com.example.ecosphereai.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ecosphereai.viewmodel.ActivityViewModel

@Composable
fun HomeScreen(
    onCardClick: (String) -> Unit = {},
    viewModel: ActivityViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 16.dp, end = 16.dp, top = 60.dp, bottom = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "🌍 EcoSphere AI",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4ADE80)
        )

        Text(
            text = "Save Earth Together",
            fontSize = 14.sp,
            color = Color(0xFF94A3B8)
        )

        EcoCard("🤖 EcoMind AI")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            EcoCard("♻️ Waste2Worth", Modifier.weight(1f)) { onCardClick("waste") }
            EcoCard("🍲 FoodSaver", Modifier.weight(1f)) { onCardClick("food") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            EcoCard("🎮 EcoQuest", Modifier.weight(1f)) { onCardClick("quest") }
            EcoCard("🌍 Carbon", Modifier.weight(1f)) { onCardClick("carbon") }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF111827)),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    "🌱 Waste Saved: ${viewModel.totalWasteSaved.toInt()} kg",
                    color = Color.White,
                    fontSize = 12.sp
                )
                Text(
                    "♻️ Items Reused: ${viewModel.totalItemsReused.toInt()}",
                    color = Color.White,
                    fontSize = 12.sp
                )
                Text(
                    "🍲 Meals Saved: ${viewModel.totalMealsSaved.toInt()}",
                    color = Color.White,
                    fontSize = 12.sp
                )
                Text(
                    "🌍 Carbon Saved: ${viewModel.totalCarbonSaved.toInt()} kg",
                    color = Color.White,
                    fontSize = 12.sp
                )
                Text(
                    "🏆 Eco Score: ${viewModel.totalEcoScore.toInt()}",
                    color = Color(0xFF4ADE80),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun EcoCard(
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .height(100.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxSize(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}