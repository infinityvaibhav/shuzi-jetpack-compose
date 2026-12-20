package com.example.shz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.shz.data.speech.SpeechManager
import com.example.shz.presentation.game.GameScreen
import com.example.shz.presentation.viewmodel.GameViewModel
import com.example.shz.ui.theme.ShùzìTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        val speechEngine = SpeechManager(this)

        val viewModel = GameViewModel(
            speechEngine = speechEngine
        )
        setContent {
            ShùzìTheme {
                GameScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ShùzìTheme {
        Greeting("Android")
    }
}