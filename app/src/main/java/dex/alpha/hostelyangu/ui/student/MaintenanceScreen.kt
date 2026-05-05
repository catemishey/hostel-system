package dex.alpha.hostelyangu.ui.student

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dex.alpha.hostelyangu.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaintenanceScreen(
    onBackClick: () -> Unit = {}
) {
    var showDialog by remember { mutableStateOf(false) }
    val maintenanceList = remember { mutableStateListOf<MaintenanceTask>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Maintenance Requests", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(painterResource(id = R.drawable.round_arrow_back_24), contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(painterResource(id = android.R.drawable.ic_input_add), contentDescription = "Add Request")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            if (maintenanceList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No maintenance requests yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(maintenanceList) { task ->
                        MaintenanceItem(task)
                    }
                }
            }
        }

        if (showDialog) {
            NewMaintenanceDialog(
                onDismiss = { showDialog = false },
                onConfirm = { title, desc ->
                    maintenanceList.add(MaintenanceTask(title, desc, "Pending"))
                    showDialog = false
                }
            )
        }
    }
}

data class MaintenanceTask(val title: String, val description: String, val status: String)

@Composable
fun MaintenanceItem(task: MaintenanceTask) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = task.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                SuggestionChip(
                    onClick = { },
                    label = { Text(task.status) },
                    colors = SuggestionChipDefaults.suggestionChipColors(
                        containerColor = if (task.status == "Pending") Color.Yellow.copy(alpha = 0.2f) else Color.Green.copy(alpha = 0.2f)
                    )
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = task.description, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewMaintenanceDialog(onDismiss: () -> Unit, onConfirm: (String, String) -> Unit) {
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Maintenance Request") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Issue Title") })
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") }, modifier = Modifier.height(100.dp))
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(title, desc) }) { Text("Submit") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MaintenanceScreenPreview() {
    MaterialTheme {
        MaintenanceScreen()
    }
}
