package dex.alpha.hostelyangu.ui.student

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import dex.alpha.hostelyangu.db.BookingDatabase
import dex.alpha.hostelyangu.db.BookingDetails
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class StudentSelectedDetails : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bookingState = BookingState(
            roomType = intent.getStringExtra("roomType") ?: "",
            seater = intent.getStringExtra("seater") ?: "",
            gender = intent.getStringExtra("gender") ?: "",
            name = intent.getStringExtra("name") ?: "",
            email = intent.getStringExtra("email") ?: "",
            regNo = intent.getStringExtra("reg") ?: "",
            hostel = intent.getStringExtra("hostel") ?: "",
            room = intent.getStringExtra("room") ?: "",
            bed = intent.getStringExtra("bed") ?: ""
        )

        val db = Room.databaseBuilder(
            applicationContext,
            BookingDatabase::class.java,
            "booking-database"
        ).build()

        // Insert into DB
        val bookingDetails = BookingDetails(
            registrationNumber = bookingState.regNo,
            roomType = bookingState.roomType,
            seater = bookingState.seater,
            gender = bookingState.gender,
            nameOfStudent = bookingState.name,
            emailOfStudent = bookingState.email,
            hostel = bookingState.hostel,
            room = bookingState.room,
            bed = bookingState.bed
        )

        lifecycleScope.launch(Dispatchers.IO) {
            db.bookingDetailsDao().insertBookingDetails(bookingDetails)
        }

        setContent {
            StudentSelectedDetailsScreen(
                state = bookingState,
                onDeleteClick = {
                    lifecycleScope.launch(Dispatchers.IO) {
                        db.bookingDetailsDao().deleteAllBookingDetails()
                    }
                    val intent = Intent(this, StudentHome::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                },
                onFinishClick = {
                    val intent = Intent(this, StudentHome::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            )
        }
    }
}
