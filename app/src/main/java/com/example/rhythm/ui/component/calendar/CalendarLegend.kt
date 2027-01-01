package com.example.rhythm.ui.component.calendar

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.rhythm.ui.theme.EmptyColor
import com.example.rhythm.ui.theme.LoggedDay
import com.example.rhythm.ui.theme.PredictedDay
import com.example.rhythm.ui.theme.PrimaryBerry
import com.example.rhythm.ui.theme.TextPrimary


@Composable
fun CalendarLegend(modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        modifier = modifier
    ) {
        CalendarLegendItem(
            LoggedDay,
            BorderStroke(0.dp, EmptyColor),
            false,
            "Logged period"
        )
        CalendarLegendItem(
            PredictedDay,
            BorderStroke(1.dp, PrimaryBerry),
            true,
            "Predicted"
        )
        CalendarLegendItem(
            TextPrimary,
            BorderStroke(0.dp, EmptyColor),
            false,
            "Today"
        )
    }
}

@Composable
fun CalendarLegendItem(
    fillColor: Color,
    border: BorderStroke,
    isDashedBorder: Boolean,
    label: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            Modifier
                .size(10.dp)
                .background(fillColor, CircleShape)
                .then(
                    if (isDashedBorder) {
                        Modifier.dashedBorder(border, 2.dp, 2.dp)
                    } else {
                        Modifier.border(border, CircleShape)
                    }
                )
        )
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
        )
    }
}
