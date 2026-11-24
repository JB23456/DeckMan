package com.example.deckman.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.deckman.DeckManTheme
import com.example.deckman.data.Card
import com.example.deckman.viewmodel.CardViewModel
import com.example.deckman.ui.theme.*

@Composable
fun DeckScreen(model: CardViewModel) {
    val cards by model.cards.collectAsStateWithLifecycle(initialValue = emptyList())

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Deck", style = MaterialTheme.typography.headlineSmall)
        Text("Your Deck", style = MaterialTheme.typography.headlineMedium)
        Text("Find the card. Make the play.", style = MaterialTheme.typography.headlineSmall)

        //Placeholder for search fields
        TextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Search cards...") }
        )

        Text("IN YOUR DECK", style = MaterialTheme.typography.headlineSmall)
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cards, key = { it.cardName }) { card ->
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = card.cardName,
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "${card.cost}",
                            modifier = Modifier
                                .background(
                                    color = surfaceLight,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 8.dp)
                        )
                    }
                    Text(card.cardType, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(horizontal = 12.dp))
                    Text(card.cardDescription, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                    if (card.cardType == "Creature") {
                        Row(
                            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text("${card.health} Health", style = MaterialTheme.typography.bodyMedium)
                            Text("/", style = MaterialTheme.typography.bodyMedium)
                            Text("${card.damage} Damage", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}