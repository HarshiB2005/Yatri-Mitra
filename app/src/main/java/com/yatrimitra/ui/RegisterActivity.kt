package com.yatrimitra.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.yatrimitra.data.entity.User
import com.yatrimitra.databinding.ActivityRegisterBinding
import com.yatrimitra.firebase.FirebaseManager

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityRegisterBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {

            val name =
                binding.etName.text.toString().trim()

            val email =
                binding.etEmail.text.toString().trim()

            val password =
                binding.etPassword.text.toString().trim()

            if (
                name.isEmpty() ||
                email.isEmpty() ||
                password.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_LONG
                ).show()

                return@setOnClickListener
            }

            FirebaseManager.auth
                .createUserWithEmailAndPassword(
                    email,
                    password
                )

                .addOnSuccessListener { result ->

                    val uid =
                        result.user?.uid ?: ""

                    val user = User(
                        uid = uid,
                        name = name,
                        email = email
                    )

                    FirebaseManager.firestore
                        .collection("users")
                        .document(uid)
                        .set(user)

                        .addOnSuccessListener {

                            // Save user locally
                            val prefs =
                                getSharedPreferences(
                                    "YatriMitraPrefs",
                                    MODE_PRIVATE
                                )

                            prefs.edit()
                                .putString(
                                    "USER_NAME",
                                    name
                                )
                                .putString(
                                    "USER_EMAIL",
                                    email
                                )
                                .apply()

                            Toast.makeText(
                                this,
                                "Registration Successful",
                                Toast.LENGTH_SHORT
                            ).show()

                            startActivity(
                                Intent(
                                    this,
                                    LoginActivity::class.java
                                )
                            )

                            finish()
                        }
                }

                .addOnFailureListener { exception ->

                    Toast.makeText(
                        this,
                        exception.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
    }
}