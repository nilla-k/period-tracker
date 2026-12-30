package com.example.rhythm.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rhythm.ui.component.HeaderWithLogo
import com.example.rhythm.ui.component.TextBodyPrimary


@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        HeaderWithLogo(
            "Settings",
            "Your preferences"
        )
        TextBodyPrimary("Here you will see settings.")
    }
}

@Preview
@Composable
fun SettingsScreenPreview() {
    SettingsScreen()
}
