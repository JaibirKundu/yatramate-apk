// Updated by Engine 4 Full-Spectrum Offline App Architect for: class 10 hbsc ke liye application bnao jisme sara slybus sub subject ka sare les
package com.aistudio.yatramate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aistudio.yatramate.ui.theme.GeneratedAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeneratedAppTheme {
                AppDashboardScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDashboardScreen() {
    var actionCount by remember { mutableIntStateOf(0) }
    var darkAlertsEnabled by remember { mutableStateOf(true) }
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("YatraMate") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("YatraMate", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(4.dp))
                    Text("class 10 hbsc ke liye application bnao jisme sara slybus sub subject ka sare lession solution ke sath ho", style = MaterialTheme.typography.bodyMedium)
                }
            }
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("खोजें या इनपुट लिखें") },
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("स्मार्ट अलर्ट सक्रिय करें")
                Switch(checked = darkAlertsEnabled, onCheckedChange = { darkAlertsEnabled = it })
            }
            Button(
                onClick = { actionCount += 1 },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("मुख्य एक्शन चलाएं (क्लिक: $actionCount)")
            }
        }
    }
}