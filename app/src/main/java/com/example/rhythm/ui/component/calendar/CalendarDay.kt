package com.example.rhythm.ui.component.calendar

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rhythm.ui.theme.CardBackground
import com.example.rhythm.ui.theme.DeepPlum
import com.example.rhythm.ui.theme.EmptyColor
import com.example.rhythm.ui.theme.LoggedDay
import com.example.rhythm.ui.theme.MutedDate
import com.example.rhythm.ui.theme.PredictedDay
import com.example.rhythm.ui.theme.PredictedDayOutline
import com.example.rhythm.ui.theme.PrimaryBerry
import com.example.rhythm.ui.theme.TextPrimary
import com.example.rhythm.ui.theme.TextSecondary
import com.example.rhythm.ui.theme.TodayMarker


enum class CalendarDayType(
    val fillColor: Color,
    val border: BorderStroke,
    val fontColor: Color,
    val fontWeight: FontWeight
) {
    NORMAL(
        fillColor = EmptyColor,
        border = BorderStroke(0.dp, EmptyColor),
        fontColor = TextPrimary,
        fontWeight = FontWeight.Normal
    ),
    LOGGED_PERIOD(
        fillColor = LoggedDay,
        border = BorderStroke(0.dp, EmptyColor),
        fontColor = PrimaryBerry,
        fontWeight = FontWeight.Bold
    ),
    ESTIMATED_PERIOD(
        fillColor = PredictedDay,
        border = BorderStroke(1.dp, PredictedDayOutline),
        fontColor = PrimaryBerry,
        fontWeight = FontWeight.Bold
    ),
    TODAY(
        fillColor = DeepPlum,
        border = BorderStroke(0.dp, EmptyColor),
        fontColor = CardBackground,
        fontWeight = FontWeight.Bold
    ),
    SELECTED_DAY(
        fillColor = TodayMarker,
        border = BorderStroke(1.dp, TextPrimary),
        fontColor = TextPrimary,
        fontWeight = FontWeight.Normal
    ),
    MUTED_DAY(
        fillColor = EmptyColor,
        border = BorderStroke(0.dp, EmptyColor),
        fontColor = MutedDate,
        fontWeight = FontWeight.Normal

    )
}

@Composable
fun CalendarDay(
    type: CalendarDayType,
    text: String,
    onClickAction: () -> Unit,
    clickable: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .padding(8.dp, 4.dp)
            .clip(RoundedCornerShape(percent = 50))
            .clickable(clickable, onClick = onClickAction)
            .background(type.fillColor)
            .then(
                if (type == CalendarDayType.ESTIMATED_PERIOD) {
                    Modifier.dashedBorder(type.border)
                } else {
                    Modifier.border(type.border, RoundedCornerShape(percent = 50))
                }
            )
    ) {
        Text(
            text,
            textAlign = TextAlign.Center,
            color = type.fontColor,
            fontSize = 14.sp,
            fontWeight = type.fontWeight,
            modifier = Modifier
                .fillMaxWidth()
                .padding(0.dp, 5.dp)
        )
    }
}


@Composable
fun CalendarDayLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.labelSmall,
        color = TextSecondary,
        fontWeight = FontWeight.SemiBold,
        modifier = modifier
    )
}
