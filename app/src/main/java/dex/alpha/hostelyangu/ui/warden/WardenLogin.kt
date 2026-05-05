package dex.alpha.hostelyangu.ui.warden

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import dex.alpha.hostelyangu.R

import androidx.activity.compose.setContent

class WardenLogin : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Get SharedPreferences instance
        val sharedPrefs = getSharedPreferences("warden_prefs", Context.MODE_PRIVATE)

        // Check if warden is already logged in
        if (sharedPrefs.getBoolean("is_logged_in", false)) {
            val intent = Intent(this, WardenDashboard::class.java)
            startActivity(intent)
            finish()
        }

        setContent {
            WardenLoginScreen(
                onBackClick = {
                    onBackPressed()
                    finish()
                },
                onLoginClick = { user, pass ->
                    if (user == "admin" && pass == "admin") {
                        // Save the flag indicating that the warden is logged in
                        val editor: SharedPreferences.Editor = sharedPrefs.edit()
                        editor.putBoolean("is_logged_in", true)
                        editor.apply()

                        val intent = Intent(this, WardenDashboard::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this, "Wrong Credentials Entered !!", Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }
    }
}
