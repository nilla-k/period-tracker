package com.example.rhythm.ui.component.calendar

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rhythm.R
import com.example.rhythm.ui.theme.Border
import com.example.rhythm.ui.theme.CardBackground
import com.example.rhythm.ui.theme.RhythmTheme
import com.example.rhythm.ui.theme.TextSecondary

// Temp hard coded days
val daysOfWeek: List<String> = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
val firstRowDates: List<String> = listOf("", "1", "2", "3", "4", "5", "6")
val secondRowDates: List<String> = listOf("7", "8", "9", "10", "11", "12", "13")
val thirdRowDates: List<String> = listOf("14", "15", "16", "17", "18", "19", "20")
val fourthRowDates: List<String> = listOf("21", "22", "23", "24", "25", "26", "27")
val fifthRowDates: List<String> = listOf("28", "29", "30", "", "", "", "")

@Composable
fun Calendar(modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = CardBackground,
        ),
        border = BorderStroke(1.dp, Border),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(15.dp)
        ) {
            CalendarHeader()
            CalendarDates()
            CalendarLegend(
                Modifier.padding(0.dp, 18.dp, 0.dp, 0.dp)
            )
        }
    }
}

@Composable
fun CalendarDates() {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            for (day in daysOfWeek) {
                CalendarDayLabel(day, Modifier.weight(1f))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            for (date in firstRowDates) {
                if (date == "") {
                    CalendarDay(CalendarDayType.NORMAL, date, Modifier.weight(1f))
                } else {
                    CalendarDay(CalendarDayType.entries.random(), date, Modifier.weight(1f))
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            for (date in secondRowDates) {
                CalendarDay(CalendarDayType.entries.random(), date, Modifier.weight(1f))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            for (date in thirdRowDates) {
                CalendarDay(CalendarDayType.entries.random(), date, Modifier.weight(1f))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            for (date in fourthRowDates) {
                CalendarDay(CalendarDayType.entries.random(), date, Modifier.weight(1f))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            for (date in fifthRowDates) {
                if (date == "") {
                    CalendarDay(CalendarDayType.NORMAL, date, Modifier.weight(1f))
                } else {
                    CalendarDay(CalendarDayType.entries.random(), date, Modifier.weight(1f))
                }
            }
        }
    }
}

fun Modifier.dashedBorder(
    border: BorderStroke,
    dash: Dp = 3.dp,
    gap: Dp = 3.dp
) = drawBehind {
    val width = border.width.toPx()

    drawCircle(
        brush = border.brush,
        radius = (size.minDimension - width) / 2,
        style = Stroke(
            width = width,
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(dash.toPx(), gap.toPx())
            )
        )
    )
}

@Composable
fun CalendarHeader() {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth().padding(0.dp, 8.dp, 0.dp, 20.dp)
    ) {
        Text(
            "April 2026",
            fontSize = 34.sp,
            style = MaterialTheme.typography.titleLarge
        )
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            CalendarPageButton(onClick = { }) {
                Icon(
                    painterResource(R.drawable.ic_arrow_left),
                    contentDescription = "Previous month",
                    tint = TextSecondary
                )
            }
            CalendarPageButton(onClick = { }) {
                Icon(
                    painterResource(R.drawable.ic_arrow_right),
                    contentDescription = "Previous month",
                    tint = TextSecondary
                )
            }
        }
    }
}

@Preview
@Composable
fun CalendarPreview() {
    RhythmTheme {
        Calendar()
    }
}
