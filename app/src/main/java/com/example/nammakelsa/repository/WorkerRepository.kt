package com.example.nammakelsa.repository

import com.example.nammakelsa.model.Worker
import com.google.firebase.firestore.FirebaseFirestore

class WorkerRepository {

    private val firestore = FirebaseFirestore.getInstance()

    private val workersCollection =
        firestore.collection("workers")

    fun saveWorker(
        worker: Worker,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        workersCollection
            .document(worker.uid)
            .set(worker)

            .addOnSuccessListener {
                onSuccess()
            }

            .addOnFailureListener { exception ->

                onFailure(
                    exception.message ?: "Failed To Save Worker"
                )
            }
    }

    fun getWorker(
        uid: String,
        onSuccess: (Worker?) -> Unit,
        onFailure: (String) -> Unit
    ) {

        workersCollection
            .document(uid)
            .get()

            .addOnSuccessListener { document ->

                val worker =
                    document.toObject(Worker::class.java)

                onSuccess(worker)
            }

            .addOnFailureListener { exception ->

                onFailure(
                    exception.message ?: "Failed To Fetch Worker"
                )
            }
    }

    fun updateAvailability(

        uid: String,

        available: Boolean,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit
    ) {

        workersCollection
            .document(uid)

            .update(
                "available",
                available
            )

            .addOnSuccessListener {

                onSuccess()
            }

            .addOnFailureListener { exception ->

                onFailure(
                    exception.message
                        ?: "Availability Update Failed"
                )
            }
    }
}