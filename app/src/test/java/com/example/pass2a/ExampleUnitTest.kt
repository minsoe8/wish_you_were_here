package com.example.pass2a

import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun locationNameTest() {

        val location = Location(
            "Bridge",
            "Sydney, Australia",
            "10/01/2025",
            5f,
            1
        )

        assertEquals("Bridge", location.name)
    }

    @Test
    fun ratingTest() {

        val location = Location(
            "Bridge",
            "Sydney, Australia",
            "10/01/2025",
            5f,
            1
        )

        assertEquals(5f, location.rating)
    }
}