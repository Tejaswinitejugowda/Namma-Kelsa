package com.example.nammakelsa.screens.customer

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.nammakelsa.model.Worker
import androidx.compose.foundation.lazy.items

@Composable
fun WorkerDetailScreen(
    worker: Worker
) {

    val context = LocalContext.current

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
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        AsyncImage(
            model = worker.profileImage,

            contentDescription = "Profile Image",

            modifier = Modifier.size(150.dp),

            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = worker.name,

            color = Color.White,

            fontSize = 32.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = worker.skills.joinToString(", "),

            color = Color.LightGray,

            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        InfoCard(
            title = "Experience",
            value = worker.experience
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "Daily Wage",
            value = "₹${worker.dailyWage}/day"
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "Phone Number",
            value = worker.phone
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Work Photos",

            color = Color.White,

            fontSize = 24.sp,

            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyRow {

            items(worker.workImages) { imageUrl ->

                Card(
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .size(220.dp),

                    shape = RoundedCornerShape(20.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    AsyncImage(
                        model = imageUrl,

                        contentDescription = "Work Photo",

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = {

                val intent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:${worker.phone}")
                )

                context.startActivity(intent)
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF22C55E)
            )
        ) {

            Text(
                text = "📞 Call Worker",

                fontSize = 20.sp,

                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun InfoCard(
    title: String,
    value: String
) {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = title,

                fontWeight = FontWeight.Bold,

                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,

                fontSize = 16.sp
            )
        }
    }
}