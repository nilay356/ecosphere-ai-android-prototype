package com.example.ecosphereai.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ecosphereai.viewmodel.ActivityViewModel
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarbonTrackerDetailScreen(
    onBack: () -> Unit,
    viewModel: ActivityViewModel
) {
    val activityType = rememberSaveable { mutableStateOf("car") }
    val distance = rememberSaveable { mutableStateOf("") }
    val frequency = rememberSaveable { mutableStateOf("") }
    val frequencyUnit = rememberSaveable { mutableStateOf("times per week") }

    // CO2 emissions in kg per km
    val emissions = mapOf(
        "car" to 0.21,
        "bus" to 0.089,
        "train" to 0.041,
        "bike" to 0.0,
        "walk" to 0.0,
        "flight" to 0.255
    )

    val activities = listOf("car", "bus", "train", "bike", "walk", "flight")
    val frequencyUnits = listOf("times per week", "times per month", "times per year")

    var calculatedCO2 = 0.0
    var annualMultiplier = 1.0

    if (distance.value.isNotEmpty() && frequency.value.isNotEmpty() &&
        distance.value.toDoubleOrNull() != null && frequency.value.toDoubleOrNull() != null) {

        annualMultiplier = when (frequencyUnit.value) {
            "times per week" -> frequency.value.toDouble() * 52
            "times per month" -> frequency.value.toDouble() * 12
            "times per year" -> frequency.value.toDouble()
            else -> 1.0
        }

        calculatedCO2 = (distance.value.toDouble() * (emissions[activityType.value] ?: 0.0) * annualMultiplier).roundToInt().toDouble()
    }

    Scaffold(
        containerColor = Color(0xFF0F172A),
        topBar = {
            TopAppBar(
                title = { Text("🌍 Carbon Tracker", color = Color.White) },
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
                text = "📊 Calculate your carbon footprint!",
                fontSize = 14.sp,
                color = Color(0xFF94A3B8),
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = "🚗 Activity Type",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4ADE80),
                modifier = Modifier.align(Alignment.Start)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                activities.forEach { activity ->
                    ActivityTypeButton(
                        label = when (activity) {
                            "car" -> "🚗"
                            "bus" -> "🚌"
                            "train" -> "🚂"
                            "bike" -> "🚴"
                            "walk" -> "🚶"
                            "flight" -> "✈️"
                            else -> activity
                        },
                        isSelected = activityType.value == activity,
                        onClick = { activityType.value = activity }
                    )
                }
            }

            Text(
                text = "${activityType.value.uppercase()} Emissions",
                fontSize = 11.sp,
                color = Color(0xFF4ADE80),
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = distance.value,
                onValueChange = { distance.value = it },
                label = { Text("Distance per trip (km)", color = Color(0xFF94A3B8)) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFF4ADE80),
                    unfocusedBorderColor = Color(0xFF1E293B),
                    cursorColor = Color(0xFF4ADE80)
                ),
                shape = RoundedCornerShape(12.dp)
            )

            Text(
                text = "📅 Frequency",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4ADE80),
                modifier = Modifier.align(Alignment.Start)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = frequency.value,
                    onValueChange = { frequency.value = it },
                    label = { Text("How many?", color = Color(0xFF94A3B8)) },
                    modifier = Modifier.weight(0.5f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFF4ADE80),
                        unfocusedBorderColor = Color(0xFF1E293B),
                        cursorColor = Color(0xFF4ADE80)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                Column(
                    modifier = Modifier.weight(0.5f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    frequencyUnits.forEach { unit ->
                        FrequencyUnitButton(
                            label = unit,
                            isSelected = frequencyUnit.value == unit,
                            onClick = { frequencyUnit.value = unit }
                        )
                    }
                }
            }

            if (calculatedCO2 > 0 && distance.value.isNotEmpty() && frequency.value.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Annual CO2 Emissions",
                            fontSize = 12.sp,
                            color = Color(0xFF94A3B8)
                        )
                        Text(
                            text = "${calculatedCO2.roundToInt()} kg CO2/year",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4ADE80)
                        )
                        Text(
                            text = getRanking(calculatedCO2),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = getRankingColor(calculatedCO2),
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        viewModel.addActivity(
                            type = "carbon",
                            title = "Carbon: ${activityType.value}",
                            amount = calculatedCO2,
                            unit = "kg CO2/year",
                            description = "${distance.value}km ${frequency.value} times ${frequencyUnit.value}"
                        )
                        onBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4ADE80)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "✅ Log Carbon Footprint",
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
fun ActivityTypeButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .height(40.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFF4ADE80) else Color(0xFF1E293B)
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.Black else Color.White
        )
    }
}

@Composable
fun FrequencyUnitButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(32.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFF4ADE80) else Color(0xFF111827)
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.Black else Color(0xFF4ADE80)
        )
    }
}

fun getRanking(co2: Double): String {
    return when {
        co2 < 500 -> "🌟 Excellent! Very low carbon footprint"
        co2 < 1000 -> "⭐ Good! Below average emissions"
        co2 < 2000 -> "👍 Average emissions"
        co2 < 5000 -> "⚠️ High emissions - Consider alternatives"
        else -> "🚨 Very high! Switch to public transport/bike"
    }
}

fun getRankingColor(co2: Double): Color {
    return when {
        co2 < 500 -> Color(0xFF4ADE80) // Green
        co2 < 1000 -> Color(0xFF4ADE80) // Green
        co2 < 2000 -> Color(0xFFFBBF24) // Yellow
        co2 < 5000 -> Color(0xFFF97316) // Orange
        else -> Color(0xFFEF4444) // Red
    }
}