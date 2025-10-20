package com.example.formpendaftaran

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.formpendaftaran.databinding.ActivityOutputBinding

class OutputActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOutputBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOutputBinding.inflate(layoutInflater)
        setContentView(binding.root)

        displayUserData()
    }

    private fun displayUserData() {
        val userData = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("USER_DATA", UserData::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("USER_DATA")
        }

        userData?.let {
            binding.tvFirstName.text = it.fullName
            binding.tvUsername.text = it.username
            binding.tvAge.text = it.age
            binding.tvEmail.text = it.email
            binding.tvGender.text = it.gender
        }
    }
}