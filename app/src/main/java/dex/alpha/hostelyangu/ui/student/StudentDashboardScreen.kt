package dex.alpha.hostelyangu.ui.student

import androidx.compose.foundation.layout.*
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import dex.alpha.hostelyangu.ui.theme.HostelYanguTheme
import dex.alpha.hostelyangu.ui.components.StepProgressBar

enum class BookingStep {
    ROOM_TYPE, SEATER, HOSTEL, BASIC_DETAILS, ROOM, BED
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentDashboardScreen(
    viewModel: StudentDashboardViewModel = viewModel(),
    onBackClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {},
    onBookingComplete: (BookingState) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()

    HostelYanguTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "Book Your Hostel",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            if (uiState.currentStep == BookingStep.ROOM_TYPE) {
                                onBackClick()
                            } else {
                                viewModel.navigateBack()
                            }
                        }) {
                            Icon(
                                painter = painterResource(id = R.drawable.round_arrow_back_24),
                                contentDescription = "Back"
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = onLogoutClick) {
                            Icon(
                                painter = painterResource(id = R.drawable.round_logout_24),
                                contentDescription = "Logout",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                // Progress Indicator
                StepProgressBar(
                    currentStep = uiState.currentStep.ordinal,
                    totalSteps = BookingStep.entries.size
                )

                Box(modifier = Modifier.weight(1f)) {
                    AnimatedContent(
                        targetState = uiState.currentStep,
                        transitionSpec = {
                            val direction = if (targetState.ordinal > initialState.ordinal) 1 else -1
                            (slideInHorizontally { direction * it } + fadeIn())
                                .togetherWith(slideOutHorizontally { -direction * it } + fadeOut())
                                .using(SizeTransform(clip = false))
                        },
                        label = "StepTransition"
                    ) { step ->
                        when (step) {
                            BookingStep.ROOM_TYPE -> SelectionScreen(
                                title = "Who are you booking for?",
                                subtitle = "Select your gender category to see relevant hostels.",
                                options = listOf("Male", "Female"),
                                selectedOption = uiState.roomType,
                                onOptionSelected = { viewModel.updateRoomType(it) }
                            )
                            BookingStep.SEATER -> SelectionScreen(
                                title = "Choose Room Capacity",
                                subtitle = "How many students will share the room?",
                                options = listOf("1 Seater", "2 Seater", "3 Seater", "4 Seater"),
                                selectedOption = uiState.seater,
                                onOptionSelected = { viewModel.updateSeater(it) }
                            )
                            BookingStep.HOSTEL -> SelectionScreen(
                                title = "Pick a Hostel",
                                subtitle = "Browse available residences for your category.",
                                options = listOf("Hostel A", "Hostel B", "Hostel C", "Executive Wing"),
                                selectedOption = uiState.hostel,
                                onOptionSelected = { viewModel.updateHostel(it) }
                            )
                            BookingStep.BASIC_DETAILS -> BasicDetailsScreen(
                                onNext = { name, reg, email, gender ->
                                    viewModel.updateBasicDetails(name, reg, email, gender)
                                }
                            )
                            BookingStep.ROOM -> SelectionScreen(
                                title = "Select Room Number",
                                subtitle = "Available rooms in ${uiState.hostel}",
                                options = listOf("101", "102", "205", "308"),
                                selectedOption = uiState.room,
                                onOptionSelected = { viewModel.updateRoom(it) }
                            )
                            BookingStep.BED -> BedScreen(
                                seater = uiState.seater,
                                onNext = { 
                                    viewModel.updateBed(it)
                                    onBookingComplete(viewModel.uiState.value)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StudentDashboardScreenPreview() {
    MaterialTheme {
        StudentDashboardScreen()
    }
}
