package com.example.rhythm.ui.component

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PrimaryButton(text: String, onClickAction: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClickAction,
        modifier
    ) {
        Text(text)
    }
}

@Preview
@Composable
fun PrimaryButtonPreview() {
    PrimaryButton("Primary action", {})
}
