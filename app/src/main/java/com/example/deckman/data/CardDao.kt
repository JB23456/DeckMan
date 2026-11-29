package com.example.deckman.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CardDao {
    @Query("SELECT * FROM cards ORDER BY cardName ASC")
    fun observeCards(): Flow<List<Card>>

    @Query("SELECT * FROM cards WHERE cardName = :cardName")
    suspend fun getCardByName(cardName: String): Card?

    @Query("SELECT * FROM cards WHERE (cardName LIKE :search OR cardDescription LIKE :search) AND (:type = 'All' OR cardType = :type) ORDER BY cardName ASC")
    fun observeCardsByTypeAndNameOrDescription(search: String, type: String): Flow<List<Card>>

    @Query("UPDATE cards SET cardName = :cardName, cardType = :cardType, cost = :cost, cardDescription = :cardDescription, health = :health, damage = :damage WHERE cardName = :existingCardName")
    suspend fun updateCard(existingCardName: String, cardName: String, cardType: String, cost: Int, cardDescription: String, health: Int?, damage: Int?)

    @Insert
    suspend fun insert(card: Card)

    @Delete
    suspend fun delete(card: Card)
}