package com.example.lab1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    var currentDestination by mutableStateOf(AppDestinations.PROFILE)
    var profileText by mutableStateOf("Ім'я: Олексій Коваленко")

    private val repository = ProductRepository()
    val products: List<Product> = repository.getProducts()

    fun changeProfileText() {
        profileText = if (profileText.contains("Олексій"))
            "Ім'я: Марія Шевченко"
        else
            "Ім'я: Олексій Коваленко"
    }
}