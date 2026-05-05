package dex.alpha.hostelyangu.ui.student

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class BookingState(
    val currentStep: BookingStep = BookingStep.ROOM_TYPE,
    val roomType: String = "",
    val seater: String = "",
    val hostel: String = "",
    val name: String = "",
    val regNo: String = "",
    val email: String = "",
    val gender: String = "Male",
    val room: String = "",
    val bed: String = ""
)

class StudentDashboardViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(BookingState())
    val uiState: StateFlow<BookingState> = _uiState.asStateFlow()

    fun updateRoomType(type: String) {
        _uiState.update { it.copy(roomType = type, currentStep = BookingStep.SEATER) }
    }

    fun updateSeater(seater: String) {
        _uiState.update { it.copy(seater = seater, currentStep = BookingStep.HOSTEL) }
    }

    fun updateHostel(hostel: String) {
        _uiState.update { it.copy(hostel = hostel, currentStep = BookingStep.BASIC_DETAILS) }
    }

    fun updateBasicDetails(name: String, regNo: String, email: String, gender: String) {
        _uiState.update { 
            it.copy(
                name = name, 
                regNo = regNo, 
                email = email, 
                gender = gender, 
                currentStep = BookingStep.ROOM 
            ) 
        }
    }

    fun updateRoom(room: String) {
        _uiState.update { it.copy(room = room, currentStep = BookingStep.BED) }
    }

    fun updateBed(bed: String) {
        _uiState.update { it.copy(bed = bed) }
    }

    fun navigateBack() {
        _uiState.update { 
            if (it.currentStep.ordinal > 0) {
                it.copy(currentStep = BookingStep.entries[it.currentStep.ordinal - 1])
            } else {
                it
            }
        }
    }
}
