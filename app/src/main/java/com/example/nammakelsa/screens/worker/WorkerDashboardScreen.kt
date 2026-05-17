package com.example.nammakelsa.screens.worker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.example.nammakelsa.data.FirebaseAuthManager
import com.example.nammakelsa.repository.WorkerRepository

@Composable
fun WorkerDashboardScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val repository = remember {
        WorkerRepository()
    }

    var available by remember {
        mutableStateOf(true)
    }

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF0F172A),
            Color(0xFF1E293B)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Worker Dashboard",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        DashboardCard(
            title = "My Profile",
            onClick = {
                navController.navigate("worker_profile")
            }
        )

        DashboardCard(
            title = "My Work Photos",
            onClick = {

                navController.navigate("work_photos")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(18.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Available Today",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Switch(
                    checked = available,

                    onCheckedChange = {

                        available = it

                        val uid =
                            FirebaseAuthManager
                                .getCurrentUserId() ?: ""

                        repository.updateAvailability(

                            uid = uid,

                            available = it,

                            onSuccess = {

                                Toast
                                    .makeText(
                                        context,
                                        "Availability Updated",
                                        Toast.LENGTH_SHORT
                                    )
                                    .show()
                            },

                            onFailure = { error ->

                                Toast
                                    .makeText(
                                        context,
                                        error,
                                        Toast.LENGTH_SHORT
                                    )
                                    .show()
                            }
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Text(
            text = title,

            modifier = Modifier.padding(22.dp),

            fontSize = 20.sp,

            fontWeight = FontWeight.SemiBold
        )
    }
}