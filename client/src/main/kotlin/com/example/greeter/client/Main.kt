package com.example.greeter.client

import com.example.greeter.client.di.DaggerClientComponent

fun main () {
    val component = DaggerClientComponent.create()
    val greeterClient = component.client()

    // Use runBlocking to call the suspend function greet
    kotlinx.coroutines.runBlocking {
        greeterClient.greet("Brandon M")
    }
}