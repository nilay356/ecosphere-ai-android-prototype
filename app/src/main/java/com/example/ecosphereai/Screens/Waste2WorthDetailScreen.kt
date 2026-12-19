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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ecosphereai.viewmodel.ActivityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Waste2WorthDetailScreen(
    onBack: () -> Unit,
    viewModel: ActivityViewModel
) {
    val selectedWaste = rememberSaveable { mutableStateOf("") }
    val selectedCreation = rememberSaveable { mutableStateOf("") }
    val customCreation = rememberSaveable { mutableStateOf("") }

    val wasteIdeas = mapOf(
        "👕 Old Clothes" to listOf(
            "🎒 Tote Bag",
            "🧣 Scarf/Headband",
            "🪡 Patchwork Quilt",
            "🎨 Wall Art",
            "👜 Clutch Purse"
        ),
        "🍾 Plastic Bottles" to listOf(
            "🌱 Plant Planter",
            "💧 Watering Can",
            "🏮 Lantern/Light",
            "🎨 Decorative Vase",
            "🧸 Toy/Game"
        ),
        "📦 Cardboard Boxes" to listOf(
            "📚 Storage Box",
            "🏠 Cat House",
            "🎮 Game/Puzzle",
            "🎁 Gift Box",
            "🛏️ Pet Bed"
        ),
        "🥫 Glass Jars" to listOf(
            "🕯️ Candle Holder",
            "🌿 Terrarium",
            "📦 Storage Container",
            "🎨 Painted Art",
            "💡 Lamp Base"
        ),
        "🧻 Newspaper/Magazines" to listOf(
            "🎨 Papier-mâché",
            "📓 Notebook",
            "🎁 Wrapping Paper",
            "🌱 Seed Starter",
            "🎯 Collage Art"
        ),
        "🔌 Electronics" to listOf(
            "♻️ Recycle Properly",
            "🎨 Art Installation",
            "🔧 Parts Reuse",
            "🎓 Educational Tool",
            "⚙️ Mechanical Art"
        )
    )

    Scaffold(
        containerColor = Color(0xFF0F172A),
        topBar = {
            TopAppBar(
                title = { Text("♻️ Waste2Worth", color = Color.White) },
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
                text = "✨ Transform waste into treasure!",
                fontSize = 14.sp,
                color = Color(0xFF94A3B8),
                modifier = Modifier.padding(top = 12.dp)
            )

            Text(
                text = "📋 What type of waste do you have?",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4ADE80),
                modifier = Modifier.align(Alignment.Start)
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                wasteIdeas.keys.forEach { wasteType ->
                    WasteTypeButton(
                        label = wasteType,
                        isSelected = selectedWaste.value == wasteType,
                        onClick = {
                            selectedWaste.value = wasteType
                            selectedCreation.value = ""
                            customCreation.value = ""
                        }
                    )
                }
            }

            if (selectedWaste.value.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "💡 Ideas for ${selectedWaste.value}:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4ADE80)
                        )

                        wasteIdeas[selectedWaste.value]?.forEach { idea ->
                            IdeaButton(
                                idea = idea,
                                isSelected = selectedCreation.value == idea,
                                onClick = {
                                    selectedCreation.value = idea
                                    customCreation.value = ""
                                }
                            )
                        }
                    }
                }

                Text(
                    text = "or create your own idea:",
                    fontSize = 11.sp,
                    color = Color(0xFF94A3B8),
                    modifier = Modifier.align(Alignment.Start)
                )

                OutlinedTextField(
                    value = customCreation.value,
                    onValueChange = { customCreation.value = it },
                    label = { Text("Your custom creation", color = Color(0xFF94A3B8)) },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Describe your unique idea...", fontSize = 11.sp) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFF4ADE80),
                        unfocusedBorderColor = Color(0xFF1E293B),
                        cursorColor = Color(0xFF4ADE80)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        val creation = if (customCreation.value.isNotEmpty()) {
                            customCreation.value
                        } else {
                            selectedCreation.value
                        }

                        if (creation.isNotEmpty()) {
                            viewModel.addActivity(
                                type = "waste",
                                title = "Created: $creation",
                                amount = 1.0,
                                unit = "creation",
                                description = "From ${selectedWaste.value}"
                            )
                            onBack()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4ADE80)),
                    shape = RoundedCornerShape(12.dp),
                    enabled = selectedCreation.value.isNotEmpty() || customCreation.value.isNotEmpty()
                ) {
                    Text(
                        text = "✅ Log Creation",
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
fun WasteTypeButton(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFF4ADE80) else Color(0xFF1E293B)
        ),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.Black else Color.White
        )
    }
}

@Composable
fun IdeaButton(
    idea: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(36.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFF4ADE80) else Color(0xFF111827)
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = idea,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.Black else Color(0xFF4ADE80)
        )
    }
}