package com.example.pass2a

import java.io.Serializable

data class Location(
    var name: String,
    var place: String,
    var visitDate: String,
    var rating: Float,
    var imageRes: Int
) : Serializable
