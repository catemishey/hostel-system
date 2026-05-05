package dex.alpha.hostelyangu.ui.warden

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import dex.alpha.hostelyangu.db.BookingDatabase
import dex.alpha.hostelyangu.ui.theme.HostelYanguTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CheckStudentDetails : ComponentActivity() {

    private lateinit var db: BookingDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        db = Room.databaseBuilder(
            applicationContext,
            BookingDatabase::class.java,
            "booking-database"
        ).build()

        setContent {
            HostelYanguTheme {
                val bookingList by db.bookingDetailsDao().getAllBookingDetailsFlow().collectAsState(initial = emptyList())
                
                CheckStudentDetailsScreen(
                    bookingList = bookingList,
                    onBackClick = { finish() },
                    onDeleteAllClick = {
                        lifecycleScope.launch(Dispatchers.IO) {
                            db.bookingDetailsDao().deleteAllBookingDetails()
                        }
                    }
                )
            }
        }
    }
}
