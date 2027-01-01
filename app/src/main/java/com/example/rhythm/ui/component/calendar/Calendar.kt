package com.example.rhythm.ui.component.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rhythm.ui.theme.Border
import com.example.rhythm.ui.theme.CardBackground
import com.example.rhythm.ui.theme.PredictedDay
import com.example.rhythm.ui.theme.PrimaryBerry
import com.example.rhythm.ui.theme.RhythmTheme

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Calendar(viewModel: CalendarViewModel, modifier: Modifier = Modifier) {
    val monthData by viewModel.monthData.collectAsStateWithLifecycle()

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
            CalendarHeader(
                monthData.title,
                { viewModel.showNextMonth() },
                { viewModel.showPreviousMonth() }
            )
            CalendarDates(monthData.dateRows, viewModel)
            CalendarLegend(
                Modifier.padding(0.dp, 18.dp, 0.dp, 0.dp)
            )
            if (monthData.month != viewModel.today.month) {
                Button(
                    { viewModel.showTodayMonth() },
                    colors = ButtonDefaults.buttonColors().copy(
                        containerColor = PredictedDay
                    ),
                    contentPadding = PaddingValues(14.dp, 0.dp),
                    modifier = Modifier
                        .align(Alignment.End)
                        .clip(RoundedCornerShape(24.dp))
                        .padding(0.dp, 6.dp, 0.dp, 0.dp)
                ) {
                    Text(
                        "Back to today",
                        color = PrimaryBerry,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarDates(
    dateRows: List<CalendarRowData>,
    viewModel: CalendarViewModel
) {
    var selectedDate by rememberSaveable { mutableStateOf("") }

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            for (day in viewModel.daysOfWeek) {
                CalendarDayLabel(day, Modifier.weight(1f))
            }
        }
        for ((days) in dateRows) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                for ((label, type) in days) {
                    CalendarDay(
                        if (selectedDate == label
                            && type != CalendarDayType.TODAY
                            && type != CalendarDayType.MUTED_DAY) CalendarDayType.SELECTED_DAY
                        else type,
                        label,
                        { selectedDate = label },
                        clickable = type != CalendarDayType.MUTED_DAY,
                        Modifier.weight(1f),
                    )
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

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun CalendarPreview() {
    val viewModel = CalendarViewModel()
    RhythmTheme {
        Calendar(viewModel)
    }
}
