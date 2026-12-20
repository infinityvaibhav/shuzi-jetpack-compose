package com.example.shz.presentation.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shz.data.model.GameUiState
import com.example.shz.presentation.viewmodel.GameViewModel
import com.example.shz.ui.theme.ShùzìTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    modifier: Modifier = Modifier,
    viewModel: GameViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showPinyin by rememberSaveable { mutableStateOf(true) }
    val currentOption = uiState.currentOption

    // Playing audio
    LaunchedEffect(currentOption) {
        currentOption?.let {
            viewModel.playAudio(it.chines)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "数字 Shùzì",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            GameProgressBarView(
                currentQuestion = uiState.currentQuestion,
                totalQuestions = viewModel.totalQuestions,
                score = uiState.score
            )
            currentOption?.let { option ->
                ShuziDisplayView(
                    number = option,
                    showPinyin = showPinyin,
                    onPlayAudio =  { viewModel.playAudio(option.chines)},
                    onTogglePinyin = { showPinyin = !showPinyin }
                )
            }
            QuizGridView(
                options = uiState.options,
                onAnswerSelect = { option ->
                    viewModel.selectOption(option)
                }
            )

            if (uiState.isGameOver) {
                GameOverDialogView(
                    score = uiState.score,
                    totalQuestions = viewModel.totalQuestions,
                    onRestart = {
                        viewModel.resetGame()
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GameScreenPreview() {
    ShùzìTheme {
        GameScreen()
    }
}