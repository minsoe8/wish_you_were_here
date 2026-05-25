package com.example.pass2a

import java.io.Serializable

data class Location(
    val name: String,
    val place: String,
    val visitDate: String,
    val rating: Float,
    val imageRes: Int
) : Serializable