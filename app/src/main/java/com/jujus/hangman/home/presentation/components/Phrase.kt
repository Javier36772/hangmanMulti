package com.jujus.hangman.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jujus.hangman.home.presentation.components.macrocomponents.Letter

@Composable
fun Phrase (secredWord : String, guessedLetters: List<Char>){


    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.Center

    ) {
        secredWord.forEach { char ->
            val displayChar = if (guessedLetters.contains(char.uppercaseChar())) {
                char.toString()
            } else {
                " "
            }

            Letter(char = displayChar)
        }

    }
}