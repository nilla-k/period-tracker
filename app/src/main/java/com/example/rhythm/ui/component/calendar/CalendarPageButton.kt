package com.example.rhythm.ui.component.calendar

import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.rhythm.ui.theme.CalendarControls
import com.example.rhythm.ui.theme.TextPrimary
import com.example.rhythm.ui.theme.TextSecondary
import com.example.rhythm.ui.theme.TodayMarker


@Composable
fun CalendarPageButton(
    onClick: () -> Unit,
    buttonContent: @Composable () -> Unit
) {
    IconButton(
        onClick = onClick,
        colors = IconButtonColors(
            containerColor = CalendarControls,
            contentColor = TextSecondary,
            disabledContainerColor = TodayMarker,
            disabledContentColor = TextPrimary
        ),
        modifier = Modifier.size(38.dp)
    ) {
        buttonContent()
    }
}
