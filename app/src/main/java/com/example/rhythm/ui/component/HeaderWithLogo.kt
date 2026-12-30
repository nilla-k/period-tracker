package com.example.rhythm.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Plain elements - intended to be wrapped in a Column
 */
@Composable
fun HeaderWithLogo(title: String, subtitle: String, modifier: Modifier = Modifier) {
    TextLogo()
    Header(
        title,
        subtitle,
        modifier = modifier.fillMaxWidth()
    )
}
