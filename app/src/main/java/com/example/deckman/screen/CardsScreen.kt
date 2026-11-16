package com.example.deckman.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.deckman.data.Card
import com.example.deckman.viewmodel.CardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardsScreen(model: CardViewModel) {
    val cards by model.cards.collectAsStateWithLifecycle(initialValue = emptyList())
    var showAdd by rememberSaveable { mutableStateOf(false) }
    var cardName by rememberSaveable { mutableStateOf("") }
    var cardType by rememberSaveable { mutableStateOf("") }
    var cost by rememberSaveable { mutableStateOf("") }
    var cardDescription by rememberSaveable { mutableStateOf("") }
    var health by rememberSaveable { mutableStateOf("") }
    var damage by rememberSaveable { mutableStateOf("") }
    var pendingDelete by remember { mutableStateOf<Card?>(null) }
    val options = listOf("Creature", "Spell", "Item")
    var expanded by remember { mutableStateOf(false) }
    var selectedOptionText by remember { mutableStateOf(options[0]) }

    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Manage Cards", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = { showAdd = true }) { Text("Add card") }
        if (cards.isEmpty()) Text("Add your first card using the button.")
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cards, key = { it.cardName }) { card ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(card.cardName, style = MaterialTheme.typography.titleMedium)
                        Text("${card.cardType} - Cost: ${card.cost}")
                        Text(card.cardDescription)
                        TextButton(onClick = { pendingDelete = card }) {
                            Text("Delete card")
                        }
                    }
                }
            }
        }
    }
    if (showAdd) {
        AlertDialog(
            onDismissRequest = { showAdd = false },
            title = { Text("Add a card") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = cardName,
                            onValueChange = { cardName = it },
                            label = { Text("Name") },
                            modifier = Modifier.weight(2f)
                        )
                        OutlinedTextField(
                            value = cost,
                            onValueChange = { cost = it },
                            label = { Text("Cost") },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = {
                            expanded = !expanded
                        }
                    ) {
                        TextField(
                            readOnly = true,
                            value = selectedOptionText,
                            onValueChange = { },
                            label = { Text("Type") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(
                                    expanded = expanded
                                )
                            },
                            colors = ExposedDropdownMenuDefaults.textFieldColors(),
                            modifier = Modifier.menuAnchor()
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = {
                                expanded = false
                            }
                        ) {
                            options.forEach { selectionOption ->
                                DropdownMenuItem(
                                    text = { Text(selectionOption) },
                                    onClick = {
                                        selectedOptionText = selectionOption
                                        cardType = selectionOption
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = cardDescription,
                        onValueChange = { cardDescription = it },
                        label = { Text("Description") }
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = health,
                            onValueChange = { health = it },
                            label = { Text("Health") },
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = damage,
                            onValueChange = { damage = it },
                            label = { Text("Damage") },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = cardName.isNotBlank() && cardType.isNotBlank() &&
                        cost.toIntOrNull() != null && cardDescription.isNotBlank(),
                    onClick = {
                        model.addCard(
                            cardName = cardName,
                            cardType = cardType,
                            cost = cost.toInt(),
                            cardDescription = cardDescription,
                            health = health.toIntOrNull() ?: 0,
                            damage = damage.toIntOrNull() ?: 0
                        )
                        showAdd = false
                        cardName = ""
                        cardType = ""
                        cost = ""
                        cardDescription = ""
                        health = ""
                        damage = ""
                    }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showAdd = false }) { Text("Cancel") }
            }
        )
    }
    pendingDelete?.let { card ->
        AlertDialog(
            onDismissRequest = { pendingDelete = null },
            title = { Text("Delete this card") },
            text = { Text(card.cardName) },
            confirmButton = {
                TextButton(onClick = {
                    model.deleteCard(card)
                    pendingDelete = null
                }) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { pendingDelete = null }) { Text("Keep") }
            }
        )
    }
}
