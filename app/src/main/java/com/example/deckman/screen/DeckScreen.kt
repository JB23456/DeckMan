package com.example.deckman.screen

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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import com.example.deckman.R
import com.example.deckman.data.Card
import com.example.deckman.viewmodel.CardViewModel
import com.example.deckman.ui.theme.*

@Composable
fun DeckScreen(model: CardViewModel) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedType by rememberSaveable { mutableStateOf("All") }
    val cardsFlow = remember(searchQuery, selectedType) {
        model.observeCardsByTypeAndNameOrDescription(searchQuery, selectedType)
    }
    val cards by cardsFlow.collectAsStateWithLifecycle(initialValue = emptyList())
    val filters = listOf(
        stringResource(R.string.all) to stringResource(R.string.all),
        stringResource(R.string.creatures) to stringResource(R.string.creature),
        stringResource(R.string.spells) to stringResource(R.string.spell),
        stringResource(R.string.items) to stringResource(R.string.item)
    )

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(stringResource(R.string.deck_header), style = MaterialTheme.typography.headlineSmall)
        Text(stringResource(R.string.deck_title), style = MaterialTheme.typography.headlineMedium)
        Text(stringResource(R.string.deck_subtitle), style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.search_placeholder)) },
            singleLine = true
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            filters.forEach { (label, type) ->
                val selected = selectedType == type
                if (selected) {
                    Button(
                        onClick = { selectedType = type },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp)
                    ) {
                        Text(label)
                    }
                } else {
                    OutlinedButton(
                        onClick = { selectedType = type },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp)
                    ) {
                        Text(label)
                    }
                }
            }
        }

        Text(stringResource(R.string.in_your_deck), style = MaterialTheme.typography.headlineSmall)
        if (cards.isEmpty()) {
            Text(stringResource(R.string.no_cards_match), style = MaterialTheme.typography.bodyMedium, modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(16.dp))
        } else {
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
                        if (card.cardType == stringResource(R.string.creature)) {
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                card.health?.let { Text(stringResource(R.string.health_on_card, it), style = MaterialTheme.typography.bodyMedium) }
                                Text("/", style = MaterialTheme.typography.bodyMedium)
                                card.damage?.let { Text(stringResource(R.string.damage_on_card, it), style = MaterialTheme.typography.bodyMedium) }
                            }
                        }
                    }
                }
            }
        }
    }
}