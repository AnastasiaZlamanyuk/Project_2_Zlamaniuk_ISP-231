package com.example.proect2_telyatnikova_isp_231
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TemperatureConverter()
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun TemperatureConverter() {
    var cel by remember { mutableStateOf("") }
    var fah by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Конвертер температур") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = cel,
                onValueChange = { newValue ->
                    cel = newValue
                    if (newValue.isNotEmpty()) {
                        val c = newValue.toDoubleOrNull() ?: 0.0
                        fah = "%.2f".format(c * 9 / 5 + 32)
                    } else {
                        fah = ""
                    }
                },
                label = { Text("°C") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = fah,
                onValueChange = {  },
                label = { Text("°F") },
                modifier = Modifier.fillMaxWidth(),
                enabled = false,
                singleLine = true
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    cel = ""
                    fah = ""
                },
                modifier = Modifier.padding(6.dp)
            ) {
                Text("Сбросить")
            }
        }
    }
}