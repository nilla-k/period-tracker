package com.example.rhythm.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rhythm.R
import com.example.rhythm.ui.theme.PrimaryBerry

@Composable
fun TextLogo(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        IconLogo(
            modifier = Modifier.padding(0.dp, 0.dp, 5.dp, 0.dp)
        )
        Text(
            "RHYTHM",
            style = MaterialTheme.typography.bodyLarge,
            color = PrimaryBerry
        )
    }
}

@Composable
fun IconLogo(modifier: Modifier = Modifier) {
    Icon(
        painterResource(R.drawable.ic_rhythm_symbol),
        contentDescription = "Rhythm",
        tint = PrimaryBerry,
        modifier = modifier
    )
}

@Preview
@Composable
fun TextLogoPreview() {
    TextLogo()
}
