package com.example.rhythm.ui.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun TextBodyPrimary(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        fontSize = 16.sp,
        style = MaterialTheme.typography.bodyLarge,
        modifier = modifier
    )
}
