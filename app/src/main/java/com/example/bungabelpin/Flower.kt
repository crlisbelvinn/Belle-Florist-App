package com.example.bungabelpin

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Flower(
    val name: String,
    val description: String,
    val photo: Int,
    val latin: String,
    val add: String,
    val category: String = "flower"
) : Parcelable
