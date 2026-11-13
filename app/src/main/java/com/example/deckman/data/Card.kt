package com.example.deckman.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cards")
data class Card(
    @PrimaryKey val cardName: String,
    val cardType: String,
    val cost: Int,
    val cardDescription: String,
    val health: Int?,
    val damage: Int?
)