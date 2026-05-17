package com.example.nammakelsa.screens.worker

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import coil.compose.AsyncImage
import com.example.nammakelsa.data.FirebaseAuthManager
import com.example.nammakelsa.model.Worker
import com.example.nammakelsa.repository.WorkerRepository
import com.example.nammakelsa.utils.ImageUploadUtils
import com.example.nammakelsa.utils.LocationUtils
import com.example.nammakelsa.utils.SkillsList


@Composable
fun WorkerProfileScreen() {

    val context = LocalContext.current

    val repository = remember {
        WorkerRepository()
    }

    var name by remember {
        mutableStateOf("")
    }

    var phone by remember {
        mutableStateOf("")
    }

    var experience by remember {
        mutableStateOf("")
    }

    var dailyWage by remember {
        mutableStateOf("")
    }

    var location by remember {
        mutableStateOf("Fetching Location...")
    }

    var latitude by remember {
        mutableStateOf(0.0)
    }

    var longitude by remember {
        mutableStateOf(0.0)
    }

    var selectedSkills by remember {
        mutableStateOf(listOf<String>())
    }

    var profileImageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    var profileImageUrl by remember {
        mutableStateOf("")
    }

    val locationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {

                LocationUtils.getCurrentLocation(

                    context = context,

                    onLocationReceived = { lat, lng ->

                        latitude = lat
                        longitude = lng

                        location =
                            "Lat: $lat\nLng: $lng"
                    },

                    onFailure = {

                        location = it
                    }
                )

            } else {

                location = "Location Permission Denied"
            }
        }

    val imagePickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri ->

            if (uri != null) {

                profileImageUri = uri

                val uid =
                    FirebaseAuthManager.getCurrentUserId() ?: ""

                ImageUploadUtils.uploadProfileImage(

                    uid = uid,

                    imageUri = uri,

                    onSuccess = { imageUrl ->

                        profileImageUrl = imageUrl

                        Toast
                            .makeText(
                                context,
                                "Image Uploaded",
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
        }

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF0F172A),
            Color(0xFF1E293B)
        )
    )

    LaunchedEffect(Unit) {

        val permissionCheck =
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            )

        if (
            permissionCheck ==
            PackageManager.PERMISSION_GRANTED
        ) {

            LocationUtils.getCurrentLocation(

                context = context,

                onLocationReceived = { lat, lng ->

                    latitude = lat
                    longitude = lng

                    location =
                        "Lat: $lat\nLng: $lng"
                },

                onFailure = {

                    location = it
                }
            )

        } else {

            locationPermissionLauncher.launch(
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Worker Profile",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier
                .size(120.dp)
                .clickable {

                    imagePickerLauncher.launch("image/*")
                },

            shape = CircleShape,

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            if (profileImageUrl.isNotEmpty()) {

                AsyncImage(
                    model = profileImageUrl,

                    contentDescription = "Profile Image",

                    modifier = Modifier.fillMaxSize()
                )

            } else {

                Column(
                    modifier = Modifier.fillMaxSize(),

                    verticalArrangement = Arrangement.Center,

                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Add Photo",
                        fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = name,

            onValueChange = {
                name = it
            },

            label = {
                Text("Full Name")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = phone,

            onValueChange = {
                phone = it
            },

            label = {
                Text("Phone Number")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = experience,

            onValueChange = {
                experience = it
            },

            label = {
                Text("Experience")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = dailyWage,

            onValueChange = {
                dailyWage = it
            },

            label = {
                Text("Daily Wage")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Select Skills",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        FlowRow {

            SkillsList.skills.forEach { skill ->

                val isSelected =
                    selectedSkills.contains(skill)

                AssistChip(

                    onClick = {

                        selectedSkills =
                            if (isSelected) {
                                selectedSkills - skill
                            } else {
                                selectedSkills + skill
                            }
                    },

                    label = {
                        Text(skill)
                    },

                    colors = AssistChipDefaults.assistChipColors(
                        containerColor =
                            if (isSelected)
                                Color(0xFF22C55E)
                            else
                                Color.White
                    ),

                    modifier = Modifier.padding(4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(18.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Work Location",

                    fontWeight = FontWeight.Bold,

                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = location
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {

                        val permissionCheck =
                            ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.ACCESS_FINE_LOCATION
                            )

                        if (
                            permissionCheck ==
                            PackageManager.PERMISSION_GRANTED
                        ) {

                            LocationUtils.getCurrentLocation(

                                context = context,

                                onLocationReceived = { lat, lng ->

                                    latitude = lat
                                    longitude = lng

                                    location =
                                        "Lat: $lat\nLng: $lng"

                                    Toast
                                        .makeText(
                                            context,
                                            "Work Location Updated",
                                            Toast.LENGTH_SHORT
                                        )
                                        .show()
                                },

                                onFailure = {

                                    Toast
                                        .makeText(
                                            context,
                                            it,
                                            Toast.LENGTH_SHORT
                                        )
                                        .show()
                                }
                            )
                        }
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF22C55E)
                    )
                ) {

                    Text("Update Work Location")
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {

                val uid =
                    FirebaseAuthManager.getCurrentUserId() ?: ""

                val worker = Worker(
                    uid = uid,
                    name = name,
                    phone = phone,
                    experience = experience,
                    dailyWage = dailyWage,
                    skills = selectedSkills,
                    profileImage = profileImageUrl,
                    lat = latitude,
                    lng = longitude
                )

                repository.saveWorker(

                    worker = worker,

                    onSuccess = {

                        Toast
                            .makeText(
                                context,
                                "Profile Saved Successfully",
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
                text = "Save Profile",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}