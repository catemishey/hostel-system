package dex.alpha.hostelyangu.ui.warden

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dex.alpha.hostelyangu.R
import dex.alpha.hostelyangu.db.BookingDetails

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckStudentDetailsScreen(
    bookingList: List<BookingDetails>,
    onBackClick: () -> Unit = {},
    onDeleteAllClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Student Selected Details",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(id = R.drawable.round_arrow_back_24),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(bookingList) { booking ->
                    StudentDetailCard(booking)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onDeleteAllClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Delete All Details")
            }
        }
    }
}

@Composable
fun StudentDetailCard(booking: BookingDetails) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Name: ${booking.nameOfStudent}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Icon(
                    painter = painterResource(
                        id = if (expanded) R.drawable.ic_arrow_up else R.drawable.ic_dropdown
                    ),
                    contentDescription = if (expanded) "Collapse" else "Expand"
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Text("Reg. No.: ${booking.registrationNumber}")
                    Text("Email: ${booking.emailOfStudent}")
                    Text("Gender: ${booking.gender}")
                    Text("Hostel: ${booking.hostel}")
                    Text("Room Type: ${booking.roomType}")
                    Text("Seater: ${booking.seater}")
                    Text("Room: ${booking.room}")
                    Text("Bed: ${booking.bed}")
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CheckStudentDetailsScreenPreview() {
    val mockData = listOf(
        BookingDetails(
            registrationNumber = "123",
            roomType = "Male",
            seater = "2 Seater",
            gender = "Male",
            nameOfStudent = "John Doe",
            emailOfStudent = "john@example.com",
            hostel = "Hostel A",
            room = "101",
            bed = "Bed 1"
        )
    )
    MaterialTheme {
        CheckStudentDetailsScreen(bookingList = mockData)
    }
}
