package com.example.deckman.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class SessionViewModel : ViewModel() {
    var cardsUnlocked by mutableStateOf(false)
        private set

    fun unlockCards() { cardsUnlocked = true }
}