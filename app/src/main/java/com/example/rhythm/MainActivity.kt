package com.example.rhythm

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.example.rhythm.ui.component.Header
import com.example.rhythm.ui.component.PrimaryButton
import com.example.rhythm.ui.component.SecondaryButton
import com.example.rhythm.ui.component.TextLogo
import com.example.rhythm.ui.history.HistoryScreen
import com.example.rhythm.ui.settings.SettingsScreen
import com.example.rhythm.ui.theme.PrimaryBerry
import com.example.rhythm.ui.theme.RhythmTheme
import com.example.rhythm.ui.theme.TextSecondary
import com.example.rhythm.ui.today.TodayScreen

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RhythmTheme {
                RhythmApp()
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@PreviewScreenSizes
@Composable
fun RhythmApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.TODAY) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                val selected = it === currentDestination
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label,
                            tint = if (selected) PrimaryBerry else TextSecondary
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            val modifier: Modifier = Modifier
                .padding(innerPadding)
                .padding(10.dp)
                .consumeWindowInsets(innerPadding)
            when (currentDestination) {
                AppDestinations.TODAY -> TodayScreen(modifier)
                AppDestinations.HISTORY -> HistoryScreen(modifier)
                AppDestinations.SETTINGS -> SettingsScreen(modifier)
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    TODAY("Today", R.drawable.ic_calendar),
    HISTORY("History", R.drawable.ic_graph),
    SETTINGS("Settings", R.drawable.ic_settings),
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(5.dp),
        modifier = modifier.padding(15.dp)
    ) {
        TextLogo()
        Header(
            "Today",
            "Tue, Apr 28",
            modifier = Modifier
                .fillMaxWidth()
                .padding(0.dp, 0.dp,5.dp, 0.dp)
        )
        Text(
            text = "Hello $name!"
        )
        PrimaryButton(
            "Hello",
            {},
            iconVector = R.drawable.ic_plus,
            modifier = Modifier.fillMaxWidth()
        )
        SecondaryButton(
            "Goodbye",
            {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RhythmTheme {
        Greeting("Android")
    }
}