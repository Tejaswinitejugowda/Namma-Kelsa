package com.example.nammakelsa.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.nammakelsa.model.Worker
import com.google.firebase.firestore.FirebaseFirestore
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class CustomerViewModel : ViewModel() {

    private val firestore =
        FirebaseFirestore.getInstance()

    var customerLat by mutableStateOf(0.0)

    var customerLng by mutableStateOf(0.0)

    var workers =
        mutableStateListOf<Worker>()
        private set

    var allWorkers =
        mutableStateListOf<Worker>()
        private set

    init {
        fetchWorkers()
    }

    private fun fetchWorkers() {

        firestore
            .collection("workers")

            .whereEqualTo("available", true)

            .addSnapshotListener { value, error ->

                if (error != null) {
                    return@addSnapshotListener
                }

                workers.clear()
                allWorkers.clear()

                value?.documents?.forEach { document ->

                    val worker =
                        document.toObject(Worker::class.java)

                    if (worker != null) {

                        workers.add(worker)
                        allWorkers.add(worker)
                    }
                }
            }
    }

    fun searchWorkers(
        query: String
    ) {

        workers.clear()

        if (query.isEmpty()) {

            workers.addAll(allWorkers)

        } else {

            val filteredWorkers =
                allWorkers.filter { worker ->

                    worker.name.contains(
                        query,
                        ignoreCase = true
                    )

                            ||

                            worker.skills.any { skill ->

                                skill.contains(
                                    query,
                                    ignoreCase = true
                                )
                            }
                }

            workers.addAll(filteredWorkers)
        }
    }
}