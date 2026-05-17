package com.example.nammakelsa.utils

import kotlin.math.*

object DistanceUtils {

    fun calculateDistanceKm(

        startLat: Double,
        startLng: Double,

        endLat: Double,
        endLng: Double

    ): Double {

        val earthRadius = 6371.0

        val dLat =
            Math.toRadians(endLat - startLat)

        val dLng =
            Math.toRadians(endLng - startLng)

        val a =
            sin(dLat / 2).pow(2) +

                    cos(Math.toRadians(startLat)) *

                    cos(Math.toRadians(endLat)) *

                    sin(dLng / 2).pow(2)

        val c =
            2 * atan2(
                sqrt(a),
                sqrt(1 - a)
            )

        return earthRadius * c
    }
}