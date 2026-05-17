package com.example.nammakelsa.screens.customer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nammakelsa.viewmodel.CustomerViewModel
import androidx.navigation.NavController
import com.google.gson.Gson
import android.net.Uri
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import com.example.nammakelsa.utils.SkillsList
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.nammakelsa.utils.LocationUtils
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext

@Composable
fun CustomerDashboardScreen(
    navController: NavController
) {

    val viewModel = remember {
        CustomerViewModel()
    }

    val workers = viewModel.workers

    val context = LocalContext.current

    var searchText by remember {
        mutableStateOf("")
    }

    var selectedSkill by remember {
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

                        viewModel.customerLat = lat
                        viewModel.customerLng = lng
                    },

                    onFailure = {

                    }
                )
            }
        }


    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF111827),
            Color(0xFF1F2937)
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

                    viewModel.customerLat = lat
                    viewModel.customerLng = lng
                },

                onFailure = {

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
            .padding(16.dp)
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Nearby Workers",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(

            value = searchText,

            onValueChange = {

                searchText = it

                viewModel.searchWorkers(it)
            },

            label = {
                Text("Search Workers or Skills")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        FlowRow {

            SkillsList.skills.forEach { skill ->

                val isSelected =
                    selectedSkill == skill

                AssistChip(

                    onClick = {

                        selectedSkill =
                            if (isSelected) {
                                ""
                            } else {
                                skill
                            }

                        viewModel.searchWorkers(
                            selectedSkill
                        )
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

        Spacer(modifier = Modifier.height(20.dp))

        if (workers.isEmpty()) {

            Column(
                modifier = Modifier.fillMaxSize(),

                verticalArrangement = Arrangement.Center,

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                CircularProgressIndicator()

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "No Workers Available",
                    color = Color.White
                )
            }

        } else {

            LazyColumn {

                items(workers) { worker ->

                    WorkerCard(

                        worker = worker,

                        customerLat = viewModel.customerLat,

                        customerLng = viewModel.customerLng,

                        onClick = {

                            val workerJson =
                                Uri.encode(
                                    Gson().toJson(worker)
                                )

                            navController.navigate(
                                "worker_detail/$workerJson"
                            )
                        }
                    )
                }
            }
        }
    }
}