package com.example.rhythm.ui.component.calendar

import android.os.Build
import androidx.annotation.RequiresApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate
import java.time.Month
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.temporal.WeekFields
import java.util.Locale

data class CalendarMonthDisplay(
    val title: String,
    val dateRows: List<CalendarRowData>,
    val month: Month
)

data class CalendarRowData(
    val days: List<CalendarDayData>
)

data class CalendarDayData(
    val label: String,
    val type: CalendarDayType
)

@RequiresApi(Build.VERSION_CODES.O)
class CalendarViewModel {
    val today: LocalDate = LocalDate.now()
    val daysOfWeek: List<String> = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    private var currentMonth = YearMonth.now()
    private val _monthData = MutableStateFlow(buildDisplay(currentMonth))
    val monthData = _monthData.asStateFlow()

    fun showNextMonth() = show(currentMonth.plusMonths(1))
    fun showPreviousMonth() = show(currentMonth.minusMonths(1))
    fun showTodayMonth() = show(YearMonth.now())

    private fun show(yearMonth: YearMonth) {
        currentMonth = yearMonth
        _monthData.value = buildDisplay(yearMonth)
    }

    private fun buildDisplay(yearMonth: YearMonth) = CalendarMonthDisplay(
        title = getMonthTitle(yearMonth.atDay(1)),
        dateRows = getMonthData(yearMonth),
        month = yearMonth.month
    )

    private fun getMonthData(month: YearMonth): List<CalendarRowData> {
        val firstDayOfWeek = WeekFields.of(Locale.getDefault()).firstDayOfWeek
        val leadingBlanks = (month.atDay(1).dayOfWeek.value - firstDayOfWeek.value + 7) % 7

        val currentMonthDays = (1..month.lengthOfMonth()).map { it }
        val currentMonthData = applyDayTypes(currentMonthDays, month.month)

        val previousMonthLength = month.minusMonths(1).lengthOfMonth()
        val previousMonthDays = ((previousMonthLength - leadingBlanks + 1)..previousMonthLength).map { it.toString() }
        val previousMonthData = previousMonthDays.map {
            CalendarDayData(
                it,
                CalendarDayType.MUTED_DAY
            )
        }

        val cells = previousMonthData + currentMonthData

        val trailingBlanks = (7 - cells.size % 7) % 7
        val nextMonthDays = (1..trailingBlanks).map { it.toString() }
        val nextMonthData = nextMonthDays.map {
            CalendarDayData(
                it,
                CalendarDayType.MUTED_DAY
            )
        }

        return (cells + nextMonthData)
            .chunked(7)
            .map { CalendarRowData(it) }
    }

    private fun getMonthTitle(date: LocalDate): String {
        val formatter = DateTimeFormatter.ofPattern("MMMM uuuu", Locale.ENGLISH)
        return date.format(formatter)
    }

    //TODO: Apply correct types when logic is implemented
    private fun applyDayTypes(days: List<Int>, month: Month): List<CalendarDayData> {
        return days.map { day ->
            if (month == today.month && today.dayOfMonth == day) {
                CalendarDayData(
                    day.toString(),
                    CalendarDayType.TODAY
                )
            } else {
                CalendarDayData(
                    day.toString(),
                    CalendarDayType.entries.filter {
                        it != CalendarDayType.MUTED_DAY &&
                        it != CalendarDayType.TODAY &&
                        it != CalendarDayType.SELECTED_DAY
                    }.random()
                )
            }
        }
    }
}
