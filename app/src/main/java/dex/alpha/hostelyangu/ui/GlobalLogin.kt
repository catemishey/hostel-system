package dex.alpha.hostelyangu.ui

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.compose.setContent
import dex.alpha.hostelyangu.ui.student.StudentLogin
import dex.alpha.hostelyangu.ui.warden.WardenLogin
import dex.alpha.hostelyangu.ui.theme.HostelYanguTheme

class GlobalLogin : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HostelYanguTheme {
                GlobalLoginScreen(
                    onStudentClick = {
                        startActivity(Intent(this, StudentLogin::class.java))
                    },
                    onWardenClick = {
                        startActivity(Intent(this, WardenLogin::class.java))
                    }
                )
            }
        }
    }
}

