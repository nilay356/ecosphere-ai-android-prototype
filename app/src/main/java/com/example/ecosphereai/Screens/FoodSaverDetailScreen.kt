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
fun FoodSaverDetailScreen(
    onBack: () -> Unit,
    viewModel: ActivityViewModel
) {
    val leftoverType = rememberSaveable { mutableStateOf("") }
    val selectedAction = rememberSaveable { mutableStateOf("") }
    val customAction = rememberSaveable { mutableStateOf("") }

    val leftoverActions = mapOf(
        "🍚 Rice" to listOf(
            "🥘 Make Fried Rice",
            "🍛 Make Rice Pudding",
            "🥗 Add to Salad",
            "🍲 Make Risotto",
            "🥟 Make Dumplings"
        ),
        "🍗 Chicken/Meat" to listOf(
            "🍲 Make Soup",
            "🥗 Add to Salad",
            "🌮 Make Tacos",
            "🍝 Add to Pasta",
            "🥪 Make Sandwich"
        ),
        "🥔 Vegetables" to listOf(
            "🍛 Stir-fry",
            "🍲 Make Curry",
            "🥣 Make Soup",
            "🥘 Roast",
            "🥗 Add to Salad"
        ),
        "🍞 Bread/Baked" to listOf(
            "🍮 Bread Pudding",
            "🥗 Make Croutons",
            "🍺 Breadcrumbs",
            "🧈 Toast",
            "🍖 Bread Stuffing"
        ),
        "🍝 Pasta" to listOf(
            "🍲 Pasta Bake",
            "🍛 Stir-fry",
            "🥗 Pasta Salad",
            "🍲 Soup",
            "🍲 Mac & Cheese"
        ),
        "🥬 Vegetable Scraps" to listOf(
            "🍲 Make Broth/Stock",
            "🥘 Make Soup",
            "🌱 Composting",
            "🥬 Blend into Sauce",
            "🍖 Add to Stew"
        ),
        "🍎 Fruits" to listOf(
            "🥤 Make Juice/Smoothie",
            "🍮 Make Jam",
            "🧃 Make Compote",
            "🥗 Add to Salad",
            "🌱 Compost"
        ),
        "🍳 Eggs" to listOf(
            "🍝 Egg Fried Rice",
            "🍞 Bake Cake",
            "🧈 Make Mayonnaise",
            "🍳 Omelette",
            "🥒 Pickle"
        )
    )

    Scaffold(
        containerColor = Color(0xFF0F172A),
        topBar = {
            TopAppBar(
                title = { Text("🍲 FoodSaver", color = Color.White) },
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
                text = "🔄 Give leftovers a second life!",
                fontSize = 14.sp,
                color = Color(0xFF94A3B8),
                modifier = Modifier.padding(top = 12.dp)
            )

            Text(
                text = "📋 What leftovers do you have?",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4ADE80),
                modifier = Modifier.align(Alignment.Start)
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                leftoverActions.keys.forEach { leftover ->
                    LeftoverTypeButton(
                        label = leftover,
                        isSelected = leftoverType.value == leftover,
                        onClick = {
                            leftoverType.value = leftover
                            selectedAction.value = ""
                            customAction.value = ""
                        }
                    )
                }
            }

            if (leftoverType.value.isNotEmpty()) {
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
                            text = "✨ Here's what you can do:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4ADE80)
                        )

                        leftoverActions[leftoverType.value]?.forEach { action ->
                            ActionButton(
                                action = action,
                                isSelected = selectedAction.value == action,
                                onClick = {
                                    selectedAction.value = action
                                    customAction.value = ""
                                }
                            )
                        }
                    }
                }

                Text(
                    text = "or do something else:",
                    fontSize = 11.sp,
                    color = Color(0xFF94A3B8),
                    modifier = Modifier.align(Alignment.Start)
                )

                OutlinedTextField(
                    value = customAction.value,
                    onValueChange = { customAction.value = it },
                    label = { Text("Your action", color = Color(0xFF94A3B8)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    placeholder = { Text("What will you do with this leftover?", fontSize = 11.sp) },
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
                        val action = if (customAction.value.isNotEmpty()) {
                            customAction.value
                        } else {
                            selectedAction.value
                        }

                        if (action.isNotEmpty()) {
                            viewModel.addActivity(
                                type = "food",
                                title = "Saved: $leftoverType",
                                amount = 1.0,
                                unit = "action",
                                description = action
                            )
                            onBack()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4ADE80)),
                    shape = RoundedCornerShape(12.dp),
                    enabled = selectedAction.value.isNotEmpty() || customAction.value.isNotEmpty()
                ) {
                    Text(
                        text = "✅ Save Food",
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
fun LeftoverTypeButton(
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
fun ActionButton(
    action: String,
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
            text = action,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.Black else Color(0xFF4ADE80)
        )
    }
}