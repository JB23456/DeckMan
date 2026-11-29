package com.example.deckman.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.deckman.data.Card
import com.example.deckman.data.CardDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException
class DuplicateCardException(message: String) : Exception(message)
class CardViewModel(private val dao: CardDao) : ViewModel() {
    val cards: Flow<List<Card>> = dao.observeCards()
    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun observeCardsByTypeAndNameOrDescription(search: String, type: String): Flow<List<Card>> {
        return dao.observeCardsByTypeAndNameOrDescription(
            search = "%${search.trim()}%",
            type = type
        )
    }

    fun clearError() { _error.value = null }

    fun addCard(cardName: String, cardType: String, cost: Int, cardDescription: String, health: Int, damage: Int) {
        val cleanedName = cardName.trim()
        val cleanedType = cardType.trim()
        val cleanedDescription = cardDescription.trim()
        if (cleanedType != "Creature") {
            write {
                if (dao.getCardByName(cleanedName) != null) {
                    throw DuplicateCardException(
                        "A card with the name $cleanedName already exists."
                    )
                }

                dao.insert(Card(
                    cardName = cleanedName,
                    cardType = cleanedType,
                    cost = cost,
                    cardDescription = cleanedDescription,
                    health = null,
                    damage = null)
                )
            }
        } else {
            write {
                if (dao.getCardByName(cleanedName) != null) {
                    throw DuplicateCardException(
                        "A card with the name $cleanedName already exists."
                    )
                }
                dao.insert(Card(
                    cardName = cleanedName,
                    cardType = cleanedType,
                    cost = cost,
                    cardDescription = cleanedDescription,
                    health = health,
                    damage = damage))
            }
        }
    }

    fun deleteCard(card: Card) { write { dao.delete(card) } }

    fun updateCard(existingCardName: String, cardName: String, cardType: String, cost: Int, cardDescription: String, health: Int?, damage: Int?) {
        val cleanedExistingName = existingCardName.trim()
        val cleanedName = cardName.trim()
        val cleanedType = cardType.trim()
        val cleanedDescription = cardDescription.trim()
        if (cleanedType != "Creature") {
            write { dao.updateCard(existingCardName = cleanedExistingName, cardName = cleanedName, cardType = cleanedType, cost = cost, cardDescription = cleanedDescription, health = null, damage = null) }
        } else {
            write { dao.updateCard(existingCardName = cleanedExistingName, cardName = cleanedName, cardType = cleanedType, cost = cost, cardDescription = cleanedDescription, health = health, damage = damage) }
        }
    }

    // Optional extension: temporarily connect this to a button and run once.
    fun addSampleCards() {
        write {
            repeat(200) { index ->
                dao.insert(Card(cardName = "Sample Creature", cardType = "Creature", cost = 2, cardDescription = "Sample creature description", health = 3, damage = 4))
                dao.insert(Card(cardName = "Sample Spell", cardType = "Spell", cost = 3, cardDescription = "Sample spell description", health = null, damage = null))
                dao.insert(Card(cardName = "Sample Item", cardType = "Item", cost = 1, cardDescription = "Sample item description", health = null, damage = null))
            }
        }
    }

    private fun write(action: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                action()
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (exception: Exception) {
                if (exception is DuplicateCardException) {
                    _error.value = exception.message
                } else {
                    _error.value = "Could not save the change. Please try again."
                }
            }
        }
    }

    class Factory(private val dao: CardDao) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass.isAssignableFrom(CardViewModel::class.java))
            @Suppress("UNCHECKED_CAST")
            return CardViewModel(dao) as T
        }
    }
}
