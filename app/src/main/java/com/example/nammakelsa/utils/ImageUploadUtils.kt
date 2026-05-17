package com.example.nammakelsa.utils

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage

object ImageUploadUtils {

    private val storage =
        FirebaseStorage.getInstance()

    fun uploadProfileImage(
        uid: String,
        imageUri: Uri,

        onSuccess: (String) -> Unit,

        onFailure: (String) -> Unit
    ) {

        val imageRef =
            storage.reference
                .child("workers/$uid/profile.jpg")

        imageRef.putFile(imageUri)

            .addOnSuccessListener {

                imageRef.downloadUrl
                    .addOnSuccessListener { uri ->

                        onSuccess(uri.toString())
                    }
            }

            .addOnFailureListener { exception ->

                onFailure(
                    exception.message
                        ?: "Image Upload Failed"
                )
            }
    }
}