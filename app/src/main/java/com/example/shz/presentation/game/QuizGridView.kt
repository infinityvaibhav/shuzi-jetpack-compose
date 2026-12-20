package com.example.shz.presentation.game

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shz.data.model.Option
import com.example.shz.ui.theme.ShùzìTheme

@Composable
fun QuizGridView(options: List<Option>, onAnswerSelect: (Option) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(options) { option ->
            QuizOptionCard(
                option = option,
                onClick = { onAnswerSelect(option) }
            )
        }
    }
}

@Composable
fun QuizOptionCard(option: Option, onClick: () -> Unit) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val gradient = Brush.linearGradient(
        colors = listOf(primaryColor, primaryColor.copy(0.555f))
    )

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${option.number}",
                fontSize = 80.sp,
                fontWeight = FontWeight.Bold,
                color = secondaryColor
            )
        }
    }
}

@Preview
@Composable
private fun QuizGridPreview() {
    ShùzìTheme {
        Surface {
            QuizGridView(
                options = listOf(
                    Option.ONE,
                    Option.TWO,
                    Option.THREE,
                    Option.FOUR,
                ),
                onAnswerSelect = {}
            )
        }
    }
}