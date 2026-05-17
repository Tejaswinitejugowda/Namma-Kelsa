package com.example.nammakelsa.utils

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.LocationServices

object LocationUtils {

    @SuppressLint("MissingPermission")
    fun getCurrentLocation(
        context: Context,
        onLocationReceived: (Double, Double) -> Unit,
        onFailure: (String) -> Unit
    ) {

        val fusedLocationClient =
            LocationServices
                .getFusedLocationProviderClient(context)

        fusedLocationClient
            .lastLocation

            .addOnSuccessListener { location ->

                if (location != null) {

                    onLocationReceived(
                        location.latitude,
                        location.longitude
                    )

                } else {

                    onFailure("Location not found")
                }
            }

            .addOnFailureListener { exception ->

                onFailure(
                    exception.message ?: "Failed to get location"
                )
            }
    }
}