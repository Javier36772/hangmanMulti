package com.jujus.hangman.home.presentation.viewmodels

import androidx.lifecycle.ViewModel
import com.jujus.hangman.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel : ViewModel() {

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

    fun onLetterSelected(letter: Char) {
        val upperLetter = letter.uppercaseChar()
        
        // Si ya terminó el juego o la letra ya se usó, no hacer nada
        if (_isGameOver.value || _isGameWon.value || _guessedLetters.value.contains(upperLetter)) return

        _guessedLetters.update { it + upperLetter }

        if (!_secredWord.value.contains(upperLetter)) {
            _fail.update { it + 1 }
            if (_fail.value >= 7) {
                _isGameOver.value = true
            }
        } else {
            // Comprobar si ganó
            val allLettersGuessed = _secredWord.value.all { char ->
                (_guessedLetters.value + upperLetter).contains(char.uppercaseChar())
            }
            if (allLettersGuessed) {
                _isGameWon.value = true
            }
        }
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
        _fail.value = 0
        _guessedLetters.value = emptyList()
        _isGameOver.value = false
        _isGameWon.value = false
        _secredWord.value = "AHORCADO"
    }
}