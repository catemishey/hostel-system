package dex.alpha.hostelyangu.ui.student

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dex.alpha.hostelyangu.R
import dex.alpha.hostelyangu.ui.theme.HostelYanguTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentSelectedDetailsScreen(
    state: BookingState,
    onDeleteClick: () -> Unit = {},
    onFinishClick: () -> Unit = {}
) {
    HostelYanguTheme {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Booking Summary", fontWeight = FontWeight.Bold) }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(80.dp)
                )
                
                Text(
                    text = "Booking Confirmed!",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                    modifier = Modifier.padding(top = 16.dp)
                )
                
                Text(
                    text = "Your hostel room has been reserved successfully.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp, bottom = 32.dp)
                )

                SummaryCard(state)

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = onFinishClick,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Go to Dashboard", style = MaterialTheme.typography.titleMedium)
                }

                TextButton(
                    onClick = onDeleteClick,
                    modifier = Modifier.padding(top = 8.dp),
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Cancel Booking & Delete Details")
                }
            }
        }
    }
}

@Composable
fun SummaryCard(state: BookingState) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            DetailItem("Name", state.name)
            DetailItem("Registration", state.regNo)
            DetailItem("Hostel", state.hostel)
            DetailItem("Room Type", state.roomType)
            DetailItem("Capacity", state.seater)
            DetailItem("Room No", state.room)
            DetailItem("Bed No", state.bed)
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun SummaryPreview() {
    StudentSelectedDetailsScreen(state = BookingState(
        name = "John Doe",
        regNo = "CIT/001/2023",
        hostel = "Executive Wing",
        roomType = "Male",
        seater = "2 Seater",
        room = "205",
        bed = "Bed 1"
    ))
}
