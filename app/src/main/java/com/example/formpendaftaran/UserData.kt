package com.example.formpendaftaran

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserData(
    val fullName: String,
    val username: String,
    val age: String,
    val email: String,
    val gender: String
) : Parcelable