package dex.alpha.hostelyangu.ui.warden

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import dex.alpha.hostelyangu.R
import dex.alpha.hostelyangu.ui.student.StudentSelectedDetails

import androidx.activity.compose.setContent

class WardenDashboard : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WardenDashboardScreen(
                onBackClick = {
                    onBackPressed()
                    finish()
                },
                onCheckStudentDetailsClick = {
                    val intent = Intent(this, CheckStudentDetails::class.java)
                    startActivity(intent)
                },
                onManageRoomsClick = {
                    val intent = Intent(this, Inventory::class.java)
                    startActivity(intent)
                },
                onLogoutClick = {
                    // Clear the "is_logged_in" flag in SharedPreferences
                    val sharedPrefs = getSharedPreferences("warden_prefs", Context.MODE_PRIVATE)
                    val editor: SharedPreferences.Editor = sharedPrefs.edit()
                    editor.putBoolean("is_logged_in", false)
                    editor.apply()

                    // Launch the WardenLogin activity and finish the current activity
                    val intent = Intent(this, WardenLogin::class.java)
                    startActivity(intent)
                    finish()
                }
            )
        }
    }
}
