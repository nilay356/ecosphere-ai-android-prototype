package com.example.ecosphereai.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ecosphereai.viewmodel.ActivityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcoQuestDetailScreen(
    onBack: () -> Unit,
    viewModel: ActivityViewModel
) {
    val selectedChallenge = rememberSaveable { mutableStateOf("") }
    val proofDescription = rememberSaveable { mutableStateOf("") }

    val challenges = listOf(
        "🚴 Bike Commute" to "Rode bike instead of driving",
        "💧 Water Conservation" to "Took a short shower or fixed leaks",
        "🌱 Plant a Tree" to "Planted a tree or plant",
        "♻️ Recycle Properly" to "Sorted and recycled waste",
        "🛍️ Zero Waste Shopping" to "Used reusable bags/containers",
        "📱 Reduce Screen Time" to "Limited electricity by reducing device usage",
        "🚶 Public Transport" to "Used bus, train, or walked",
        "🌾 Home Garden" to "Grew vegetables or herbs at home",
        "🧹 Clean Environment" to "Cleaned park/beach/street",
        "💡 Energy Saving" to "Switched to LED or reduced usage"
    )

    Scaffold(
        containerColor = Color(0xFF0F172A),
        topBar = {
            TopAppBar(
                title = { Text("🎮 EcoQuest - Challenges", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF111827)
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🏆 Complete a real eco-challenge!",
                fontSize = 14.sp,
                color = Color(0xFF94A3B8),
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = "📌 Pick a Challenge:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4ADE80),
                modifier = Modifier.align(Alignment.Start)
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                challenges.forEach { (challenge, description) ->
                    ChallengeSelectionButton(
                        challenge = challenge,
                        description = description,
                        isSelected = selectedChallenge.value == challenge,
                        onClick = { selectedChallenge.value = challenge }
                    )
                }
            }

            if (selectedChallenge.value.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "📸 Provide Proof (How did you complete this?)",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4ADE80),
                    modifier = Modifier.align(Alignment.Start)
                )

                OutlinedTextField(
                    value = proofDescription.value,
                    onValueChange = { proofDescription.value = it },
                    label = { Text("Evidence/Description", color = Color(0xFF94A3B8)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    placeholder = { Text(
                        "Share details: took bike for 10km, planted 3 trees, cleaned beach for 2 hours, etc.",
                        fontSize = 11.sp
                    ) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFF4ADE80),
                        unfocusedBorderColor = Color(0xFF1E293B),
                        cursorColor = Color(0xFF4ADE80)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (selectedChallenge.value.isNotEmpty() && proofDescription.value.isNotEmpty()) {
                            viewModel.addActivity(
                                type = "quest",
                                title = selectedChallenge.value,
                                amount = 1.0,
                                unit = "challenge",
                                description = proofDescription.value
                            )
                            onBack()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4ADE80)),
                    shape = RoundedCornerShape(12.dp),
                    enabled = proofDescription.value.isNotEmpty()
                ) {
                    Text(
                        text = "✅ Verify & Complete",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun ChallengeSelectionButton(
    challenge: String,
    description: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFF4ADE80) else Color(0xFF1E293B)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = challenge,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.Black else Color.White
            )
            Text(
                text = description,
                fontSize = 11.sp,
                color = if (isSelected) Color.Black.copy(alpha = 0.7f) else Color(0xFF94A3B8)
            )
        }
    }
}