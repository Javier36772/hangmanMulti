package com.jujus.hangman.shared.data.repository

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.jujus.hangman.shared.data.models.GameRoom
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class RealtimeRepository {
    // URL actualizada para tu nuevo proyecto: hangman-51260
    private val database = FirebaseDatabase.getInstance("https://hangman-51260-default-rtdb.firebaseio.com/")
    private val roomRef = database.getReference("gameRoom/defaultRoom")

    fun observeGameState(): Flow<GameRoom> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val state = snapshot.getValue(GameRoom::class.java)
                if (state != null) {
                    trySend(state)
                } else {
                    // Inicializar si está vacío para que el primer dispositivo cree la sala
                    val initialState = GameRoom(
                        roomId = "defaultRoom",
                        secretWord = "AHORCADO",
                        fails = 0,
                        isGameOver = false,
                        isGameWon = false
                    )
                    roomRef.setValue(initialState)
                    trySend(initialState)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        
        roomRef.addValueEventListener(listener)
        awaitClose { roomRef.removeEventListener(listener) }
    }

    fun updateGameState(gameState: GameRoom) {
        roomRef.setValue(gameState)
    }
}
