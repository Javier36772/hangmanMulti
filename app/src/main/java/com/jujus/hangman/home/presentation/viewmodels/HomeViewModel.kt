package com.jujus.hangman.home.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xavi.hangman.R
import com.jujus.hangman.shared.data.models.GameRoom
import com.jujus.hangman.shared.data.repository.RealtimeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    
    private val repository = RealtimeRepository()

    private val _fail = MutableStateFlow(0)
    val fail = _fail.asStateFlow()

    private val _secredWord = MutableStateFlow("AHORCADO")
    val secretWord = _secredWord.asStateFlow()

    private val _guessedLetters = MutableStateFlow(listOf<Char>())
    val guessedLetters = _guessedLetters.asStateFlow()

    // Estados simples para la UI
    private val _isGameOver = MutableStateFlow(false)
    val isGameOver = _isGameOver.asStateFlow()

    private val _isGameWon = MutableStateFlow(false)
    val isGameWon = _isGameWon.asStateFlow()

    private val _count = MutableStateFlow(1)
    val count = _count.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeGameState().collect { room ->
                _secredWord.value = room.secretWord
                _fail.value = room.fails
                _guessedLetters.value = room.guessedLetters.map { it[0] }
                _isGameOver.value = room.isGameOver
                _isGameWon.value = room.isGameWon
            }
        }
    }

    fun onLetterSelected(letter: Char) {
        val upperLetter = letter.uppercaseChar()
        
        if (_isGameOver.value || _isGameWon.value || _guessedLetters.value.contains(upperLetter)) return

        val newGuessedLetters = _guessedLetters.value + upperLetter
        var newFails = _fail.value
        var newIsGameOver = _isGameOver.value
        var newIsGameWon = _isGameWon.value

        if (!_secredWord.value.contains(upperLetter)) {
            newFails += 1
            if (newFails >= 7) {
                newIsGameOver = true
            }
        } else {
            val allLettersGuessed = _secredWord.value.all { char ->
                newGuessedLetters.contains(char.uppercaseChar())
            }
            if (allLettersGuessed) {
                newIsGameWon = true
            }
        }

        // Update Firebase
        repository.updateGameState(
            GameRoom(
                roomId = "defaultRoom",
                secretWord = _secredWord.value,
                guessedLetters = newGuessedLetters.map { it.toString() },
                fails = newFails,
                isGameOver = newIsGameOver,
                isGameWon = newIsGameWon
            )
        )
    }

    fun getHangmanImage(failCount: Int): Int {
        return when (failCount) {
            0 -> R.drawable.hangman_base
            1 -> R.drawable.hangman_2
            2 -> R.drawable.hangman_3
            3 -> R.drawable.hangman_4
            4 -> R.drawable.hangman_5
            5 -> R.drawable.hangman_6
            else -> R.drawable.hangman_7
        }
    }

    fun resetGame() {
        repository.updateGameState(
            GameRoom(
                roomId = "defaultRoom",
                secretWord = "AHORCADO",
                guessedLetters = emptyList(),
                fails = 0,
                isGameOver = false,
                isGameWon = false
            )
        )
    }
}
