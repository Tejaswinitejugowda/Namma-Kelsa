package com.example.nammakelsa.screens.worker

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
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
import com.example.nammakelsa.data.FirebaseAuthManager
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.example.nammakelsa.model.Worker

@Composable
fun WorkPhotosScreen() {

    val context = LocalContext.current

    val firestore = FirebaseFirestore.getInstance()

    val storage = FirebaseStorage.getInstance()

    val uid =
        FirebaseAuthManager.getCurrentUserId() ?: ""

    var workImages by remember {
        mutableStateOf(listOf<String>())
    }

    LaunchedEffect(Unit) {

        firestore
            .collection("workers")
            .document(uid)

            .get()

            .addOnSuccessListener { document ->

                val worker =
                    document.toObject(Worker::class.java)

                if (worker != null) {

                    workImages = worker.workImages
                }
            }
    }

    val imagePickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetMultipleContents()
        ) { uris ->

            uris.forEach { uri ->

                uploadWorkImage(

                    uid = uid,

                    imageUri = uri,

                    storage = storage,

                    firestore = firestore,

                    onSuccess = { imageUrl ->

                        workImages = workImages + imageUrl

                        Toast
                            .makeText(
                                context,
                                "Work Image Uploaded",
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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "My Work Photos",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {

                imagePickerLauncher.launch("image/*")
            },

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF22C55E)
            )
        ) {

            Text(
                text = "Upload Work Photos",
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        LazyRow {

            items(workImages) { imageUrl ->

                Card(
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .size(180.dp),

                    shape = RoundedCornerShape(20.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    AsyncImage(
                        model = imageUrl,

                        contentDescription = "Work Image",

                        modifier = Modifier.fillMaxSize(),

                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

fun uploadWorkImage(

    uid: String,

    imageUri: Uri,

    storage: FirebaseStorage,

    firestore: FirebaseFirestore,

    onSuccess: (String) -> Unit,

    onFailure: (String) -> Unit
) {

    val imageName =
        System.currentTimeMillis().toString()

    val imageRef =
        storage.reference
            .child("workers/$uid/$imageName.jpg")

    imageRef.putFile(imageUri)

        .addOnSuccessListener {

            imageRef.downloadUrl
                .addOnSuccessListener { uri ->

                    val imageUrl = uri.toString()

                    firestore
                        .collection("workers")
                        .document(uid)

                        .update(
                            "workImages",
                            FieldValue.arrayUnion(imageUrl)
                        )

                        .addOnSuccessListener {

                            onSuccess(imageUrl)
                        }

                        .addOnFailureListener { exception ->

                            onFailure(
                                exception.message
                                    ?: "Firestore Update Failed"
                            )
                        }
                }
        }

        .addOnFailureListener { exception ->

            onFailure(
                exception.message
                    ?: "Image Upload Failed"
            )
        }
}