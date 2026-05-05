package dex.alpha.hostelyangu.ui.student

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import com.google.firebase.auth.FirebaseAuth
import dex.alpha.hostelyangu.R

class StudentLogin : AppCompatActivity() {

    private lateinit var mAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mAuth = FirebaseAuth.getInstance()

        // Check if user is already logged in
        val currentUser = mAuth.currentUser
        if (currentUser != null) {
            // Redirect to home screen
            val intent = Intent(this, StudentHome::class.java)
            startActivity(intent)
            finish()
        }

        setContent {
            StudentLoginScreen(
                onBackClick = {
                    onBackPressed()
                    finish()
                },
                onLoginClick = { email, password ->
                    loginUser(email, password)
                },
                onRegisterClick = {
                    val intent = Intent(this, StudentRegister::class.java)
                    startActivity(intent)
                    finish()
                }
            )
        }
    }

    private fun loginUser(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        mAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(applicationContext, "Login successful!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, StudentHome::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(applicationContext, "Login failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
    }
}
