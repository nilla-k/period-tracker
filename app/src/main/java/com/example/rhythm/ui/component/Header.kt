package com.example.rhythm.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.rhythm.ui.theme.PrimaryBerry
import com.example.rhythm.ui.theme.RhythmTheme


@Composable
fun Header(title: String, subtitle: String?, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
    Text(
        title,
        fontSize = 48.sp,
        style = MaterialTheme.typography.titleLarge
    )
    if (subtitle !== null) {
        Text(
            subtitle.uppercase(),
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.bodyLarge,
            color = PrimaryBerry
        )
    }
}
}

@Preview
@Composable
fun HeaderPreview() {
    RhythmTheme {
        Header("Today", "Tue, Apr 28")
    }
}
