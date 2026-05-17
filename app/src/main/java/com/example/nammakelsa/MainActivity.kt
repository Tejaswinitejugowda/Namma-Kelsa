package com.example.nammakelsa

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.nammakelsa.data.FirebaseAuthManager
import com.example.nammakelsa.navigation.AppNavigation
import com.example.nammakelsa.ui.theme.NammaKelsaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseAuthManager.signInAnonymously(

            onSuccess = { uid ->

                Log.d("FirebaseAuth", "User UID: $uid")
            },

            onFailure = { error ->

                Log.e("FirebaseAuth", error)
            }
        )

        setContent {
            NammaKelsaTheme {
                AppNavigation()
            }
        }
    }
}