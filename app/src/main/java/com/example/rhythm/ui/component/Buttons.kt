package com.example.rhythm.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.rhythm.R

@Composable
fun PrimaryButton(text: String, onClickAction: () -> Unit, modifier: Modifier = Modifier, iconVector: Int? = null) {
    Button(
        onClick = onClickAction,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Row() {
            if (iconVector !== null) {
                Icon(
                    painterResource(iconVector),
                    contentDescription = text,
                    modifier = Modifier
                        .size(20.dp)
                        .padding(0.dp, 0.dp, 4.dp, 0.dp)
                )
            }
            Text(
                text,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun SecondaryButton(text: String, onClickAction: () -> Unit, modifier: Modifier = Modifier) {
    TextButton(
        onClick = onClickAction,
        modifier = modifier
    ) {
        Text(
            text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview
@Composable
fun PrimaryButtonPreview() {
    PrimaryButton("Primary action", {}, iconVector = R.drawable.ic_plus)
}

@Preview
@Composable
fun SecondaryButtonPreview() {
    SecondaryButton("Secondary action", {})
}
