package dex.alpha.hostelyangu.ui.student

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import dex.alpha.hostelyangu.ui.GlobalLogin

class StudentHome : AppCompatActivity() {
    private lateinit var mAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mAuth = FirebaseAuth.getInstance()
        val user = mAuth.currentUser

        setContent {
            StudentHomeScreen(
                studentName = user?.displayName ?: user?.email?.substringBefore("@") ?: "Student",
                onBookingClick = {
                    startActivity(Intent(this, StudentDashboard::class.java))
                },
                onMaintenanceClick = {
                    startActivity(Intent(this, MaintenanceActivity::class.java))
                },
                onProfileClick = {
                    startActivity(Intent(this, StudentProfileActivity::class.java))
                },
                onPaymentClick = {
                    startActivity(Intent(this, StudentPaymentActivity::class.java))
                },
                onNotificationClick = {
                    startActivity(Intent(this, StudentNotificationActivity::class.java))
                },
                onLogoutClick = {
                    mAuth.signOut()
                    val intent = Intent(this, GlobalLogin::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finishAffinity()
                }
            )
        }
    }
}
