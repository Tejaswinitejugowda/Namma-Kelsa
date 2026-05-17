package com.example.nammakelsa.data

import android.util.Log
import com.google.firebase.auth.FirebaseAuth

object FirebaseAuthManager {

    private val auth = FirebaseAuth.getInstance()

    fun signInAnonymously(
        onSuccess: (String) -> Unit,
        onFailure: (String) -> Unit
    ) {

        // If already logged in
        auth.currentUser?.let {

            onSuccess(it.uid)
            return
        }

        auth.signInAnonymously()
            .addOnSuccessListener {

                val uid = it.user?.uid ?: ""

                Log.d("FirebaseAuth", "Anonymous Login Success: $uid")

                onSuccess(uid)
            }

            .addOnFailureListener { exception ->

                Log.e("FirebaseAuth", exception.message ?: "Login Failed")

                onFailure(exception.message ?: "Login Failed")
            }
    }

    fun getCurrentUserId(): String? {
        return auth.currentUser?.uid
    }
}