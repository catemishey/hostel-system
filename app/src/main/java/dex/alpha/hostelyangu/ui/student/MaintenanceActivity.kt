package dex.alpha.hostelyangu.ui.student

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import dex.alpha.hostelyangu.ui.theme.HostelYanguTheme

class MaintenanceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HostelYanguTheme {
                MaintenanceScreen(
                    onBackClick = { finish() }
                )
            }
        }
    }
}
