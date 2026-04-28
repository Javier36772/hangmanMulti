package com.jujus.hangman.home.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jujus.hangman.home.presentation.components.macrocomponents.Letter
import com.jujus.hangman.home.presentation.viewmodels.HomeViewModel
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.Alignment

@Composable
fun AlphabetTable(viewModel: HomeViewModel) {
    val alphabet = ('A'..'Z').toList()

    LazyVerticalGrid(
        columns = GridCells.Fixed(6),
        modifier = Modifier
            .fillMaxWidth()
            .height(350.dp)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(alphabet) { letter ->
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .height(50.dp)
                    .clickable {
                        viewModel.onLetterSelected(letter)
                    }
            ) {
                Letter(
                    char = letter.toString(),
                    showUnderline = false
                )
            }
        }
    }
}