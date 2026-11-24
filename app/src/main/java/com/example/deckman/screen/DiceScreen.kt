package com.example.deckman.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.deckman.viewmodel.CardViewModel

@Composable
fun DiceScreen(model: CardViewModel) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Dice", style = MaterialTheme.typography.headlineSmall)
        Text("Dice Roller", style = MaterialTheme.typography.headlineMedium)
        Text("For first turns and game changing effects", style = MaterialTheme.typography.headlineSmall)
    }
}