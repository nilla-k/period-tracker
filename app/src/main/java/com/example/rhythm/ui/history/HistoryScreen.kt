package com.example.rhythm.ui.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rhythm.ui.component.HeaderWithLogo

@Composable
fun HistoryScreen(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
    ) {
        HeaderWithLogo(
            "History",
            "Your patterns"
        )
    }
}

@Preview
@Composable
fun HistoryScreenPreview() {
    HistoryScreen()
}