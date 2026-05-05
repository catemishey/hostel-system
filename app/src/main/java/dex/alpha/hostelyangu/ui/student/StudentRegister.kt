package dex.alpha.hostelyangu.ui.student

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.setContent
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.UserProfileChangeRequest
import dex.alpha.hostelyangu.R

class StudentRegister : AppCompatActivity() {

    private lateinit var mAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mAuth = FirebaseAuth.getInstance()

        setContent {
            StudentRegisterScreen(
                onBackClick = {
                    onBackPressed()
                    finish()
                },
                onRegisterClick = { name, regNo, email, password ->
                    registerUser(name, regNo, email, password)
                },
                onLoginClick = {
                    val intent = Intent(this, StudentLogin::class.java)
                    startActivity(intent)
                    finish()
                }
            )
        }
    }

    private fun registerUser(name: String, regNo: String, email: String, password: String) {
        if (email.isEmpty() || password.isEmpty() || name.isEmpty() || regNo.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
            return
        }

        mAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val currentUser = mAuth.currentUser
                    currentUser?.let { user ->
                        val userProfileChangeRequest = UserProfileChangeRequest.Builder()
                            .setDisplayName(name)
                            .build()
                        user.updateProfile(userProfileChangeRequest)
                            .addOnCompleteListener { updateTask ->
                                if (updateTask.isSuccessful) {
                                    Toast.makeText(applicationContext, "Registration successful!", Toast.LENGTH_SHORT).show()
                                    val intent = Intent(this, StudentLogin::class.java)
                                    startActivity(intent)
                                    finish()
                                } else {
                                    Log.e("RegisterActivity", "Error: ${updateTask.exception?.message}")
                                    Toast.makeText(applicationContext, "Registration failed: ${updateTask.exception?.message}", Toast.LENGTH_SHORT).show()
                                }
                            }
                    }
                } else {
                    val exception = task.exception as FirebaseAuthException?
                    Log.e("RegisterActivity", "Error: ${exception?.errorCode} ${exception?.message}")
                    Toast.makeText(applicationContext, "Registration failed: ${exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
    }
}
