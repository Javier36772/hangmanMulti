package com.jujus.hangman.home.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jujus.hangman.home.presentation.components.AlphabetTable
import com.jujus.hangman.home.presentation.components.Gallow
import com.jujus.hangman.home.presentation.components.Header
import com.jujus.hangman.home.presentation.components.Phrase
import com.jujus.hangman.home.presentation.viewmodels.HomeViewModel


@Composable
fun HomeScreen(viewModel: HomeViewModel = viewModel()) {
    val word by viewModel.secretWord.collectAsStateWithLifecycle()
    val guessed by viewModel.guessedLetters.collectAsStateWithLifecycle()
    val isGameOver by viewModel.isGameOver.collectAsStateWithLifecycle()
    val isGameWon by viewModel.isGameWon.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()) // Añadimos scroll por si el contenido no cabe
        ) {
            Header()
            Gallow(viewModel = viewModel)
            Phrase(secredWord = word, guessedLetters = guessed)
            AlphabetTable(viewModel = viewModel)
        }

        // Diálogo de Perdiste
        if (isGameOver) {
            AlertDialog(
                onDismissRequest = { },
                title = { Text(text = "¡Perdiste!") },
                text = { Text(text = "Has agotado todos los intentos. La palabra era: $word") },
                confirmButton = {
                    Button(onClick = { viewModel.resetGame() }) {
                        Text("Intentar de nuevo")
                    }
                }
            )
        }

        // Diálogo de Ganaste
        if (isGameWon) {
            AlertDialog(
                onDismissRequest = { },
                title = { Text(text = "¡Enhorabuena!") },
                text = { Text(text = "¡Has salvado al ahorcado!") },
                confirmButton = {
                    Button(onClick = { viewModel.resetGame() }) {
                        Text("Siguiente palabra")
                    }
                }
            )
        }
    }
}