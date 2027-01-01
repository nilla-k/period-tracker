package com.example.rhythm.ui.component.calendar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rhythm.R
import com.example.rhythm.ui.theme.TextSecondary

@Composable
fun CalendarHeader(
    title: String,
    onRightArrowClick: () -> Unit,
    onLeftArrowClick: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth().padding(0.dp, 8.dp, 0.dp, 20.dp)
    ) {
        Text(
            title,
            fontSize = 34.sp,
            style = MaterialTheme.typography.titleLarge
        )
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            CalendarPageButton(onClick = onLeftArrowClick) {
                Icon(
                    painterResource(R.drawable.ic_arrow_left),
                    contentDescription = "Previous month",
                    tint = TextSecondary
                )
            }
            CalendarPageButton(onClick = onRightArrowClick) {
                Icon(
                    painterResource(R.drawable.ic_arrow_right),
                    contentDescription = "Previous month",
                    tint = TextSecondary
                )
            }
        }
    }
}
