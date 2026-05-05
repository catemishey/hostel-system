package dex.alpha.hostelyangu.ui.student

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import dex.alpha.hostelyangu.ui.GlobalLogin
import dex.alpha.hostelyangu.ui.theme.HostelYanguTheme

class StudentProfileActivity : AppCompatActivity() {
    private lateinit var mAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mAuth = FirebaseAuth.getInstance()
        
        setContent {
            HostelYanguTheme {
                StudentProfileScreen(
                    onBackClick = { finish() },
                    onLogoutClick = {
                        mAuth.signOut()
                        val intent = Intent(this, GlobalLogin::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        finish()
                    }
                )
            }
        }
    }
}
