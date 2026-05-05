package dex.alpha.hostelyangu.ui.student

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.firebase.auth.FirebaseAuth
import dex.alpha.hostelyangu.R

import androidx.activity.compose.setContent

class StudentDashboard : AppCompatActivity() {

    private lateinit var mAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mAuth = FirebaseAuth.getInstance()

        setContent {
            StudentDashboardScreen(
                onBackClick = {
                    onBackPressed()
                    finish()
                },
                onLogoutClick = {
                    mAuth.signOut()
                    startActivity(Intent(this, StudentLogin::class.java))
                    finish()
                },
                onBookingComplete = { data ->
                    val intent = Intent(this, StudentSelectedDetails::class.java).apply {
                        putExtra("roomType", data.roomType)
                        putExtra("seater", data.seater)
                        putExtra("gender", data.gender)
                        putExtra("name", data.name)
                        putExtra("email", data.email)
                        putExtra("reg", data.regNo)
                        putExtra("hostel", data.hostel)
                        putExtra("room", data.room)
                        putExtra("bed", data.bed)
                    }
                    startActivity(intent)
                    finish()
                }
            )
        }
    }
}
