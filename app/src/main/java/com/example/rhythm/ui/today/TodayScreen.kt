package com.example.rhythm.ui.today

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rhythm.ui.component.calendar.Calendar
import com.example.rhythm.ui.component.HeaderWithLogo
import com.example.rhythm.ui.component.TextBodyPrimary
import com.example.rhythm.ui.component.calendar.CalendarViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TodayScreen(modifier: Modifier = Modifier) {
val date: LocalDate = LocalDate.now()
val dateFormat: DateTimeFormatter = DateTimeFormatter.ofPattern("EEE, MMM dd")
val dateString: String = date.format(dateFormat)
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        HeaderWithLogo(
            "Today",
            dateString
        )
        TextBodyPrimary("Here you will see calendar and log period.")
        Calendar(CalendarViewModel())
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun TodayScreenPreview() {
    TodayScreen()
}
