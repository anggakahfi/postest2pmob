package com.example.formpendaftaran

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.formpendaftaran.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.btnSubmit.setOnClickListener {
            if (validateForm()) {
                submitForm()
            }
        }
    }

    private fun validateForm(): Boolean {
        val fullName = binding.etFullName.text.toString().trim()
        val username = binding.etUsername.text.toString().trim()
        val age = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()
        val selectedGenderId = binding.rgGender.checkedRadioButtonId

        when {
            fullName.isEmpty() -> {
                showToast("Full Name harus diisi")
                return false
            }
            username.isEmpty() -> {
                showToast("Username harus diisi")
                return false
            }
            age.isEmpty() -> {
                showToast("Age harus diisi")
                return false
            }
            email.isEmpty() -> {
                showToast("Email harus diisi")
                return false
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                showToast("Format email tidak valid")
                return false
            }
            selectedGenderId == -1 -> {
                showToast("Gender harus dipilih")
                return false
            }
            password.isEmpty() -> {
                showToast("Password harus diisi")
                return false
            }
            confirmPassword.isEmpty() -> {
                showToast("Confirm Password harus diisi")
                return false
            }
            password != confirmPassword -> {
                showToast("Password tidak cocok")
                return false
            }
        }

        return true
    }

    private fun submitForm() {
        val fullName = binding.etFullName.text.toString().trim()
        val username = binding.etUsername.text.toString().trim()
        val age = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()

        val gender = when (binding.rgGender.checkedRadioButtonId) {
            binding.rbMale.id -> "Laki-laki"
            binding.rbFemale.id -> "Perempuan"
            else -> ""
        }

        val userData = UserData(
            fullName = fullName,
            username = username,
            age = age,
            email = email,
            gender = gender
        )

        val intent = Intent(this, OutputActivity::class.java)
        intent.putExtra("USER_DATA", userData)
        startActivity(intent)
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}