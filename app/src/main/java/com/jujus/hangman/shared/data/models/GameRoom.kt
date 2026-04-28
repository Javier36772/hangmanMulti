package com.jujus.hangman.shared.data.models

data class GameRoom(
    val roomId: String = "",
    val secretWord: String = "AHORCADO",
    val guessedLetters: List<String> = emptyList(),
    val fails: Int = 0,
    val isGameOver: Boolean = false,
    val isGameWon: Boolean = false
)
