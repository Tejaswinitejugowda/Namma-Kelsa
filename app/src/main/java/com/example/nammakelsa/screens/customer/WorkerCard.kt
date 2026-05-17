package com.example.nammakelsa.screens.customer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.nammakelsa.model.Worker
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import com.example.nammakelsa.utils.DistanceUtils

@Composable
fun WorkerCard(
    worker: Worker,

    customerLat: Double,

    customerLng: Double,

    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = worker.profileImage,

                contentDescription = "Profile Image",

                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape),

                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.size(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = worker.name,

                    fontSize = 22.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text =
                        if (worker.skills.isNotEmpty())
                            worker.skills.joinToString(", ")
                        else
                            "No Skills",

                    fontSize = 15.sp,

                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "₹${worker.dailyWage}/day",

                    fontSize = 18.sp,

                    fontWeight = FontWeight.SemiBold,

                    color = Color(0xFF22C55E)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text =
                        if (worker.available)
                            "🟢 Available Today"
                        else
                            "🔴 Not Available",

                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                val distance =
                    DistanceUtils.calculateDistanceKm(

                        customerLat,
                        customerLng,

                        worker.lat,
                        worker.lng
                    )

                Text(
                    text =
                        String.format(
                            "%.1f km away",
                            distance
                        ),

                    fontSize = 14.sp,

                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyRow {

                    items(
                        worker.workImages.take(3)
                    ) { imageUrl ->

                        AsyncImage(
                            model = imageUrl,

                            contentDescription = "Work Photo",

                            modifier = Modifier
                                .padding(end = 8.dp)
                                .size(70.dp)
                                .clip(RoundedCornerShape(12.dp)),

                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }
    }
}