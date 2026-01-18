package com.example.greeter.server

import com.example.greeter.server.di.DaggerServerComponent

fun main () {
    val component = DaggerServerComponent.create()
    val server = component.server()
    server.start()
    println("Server started on port 50051")

    // Registers code to run when the JVM is shutting down
    Runtime.getRuntime().addShutdownHook(Thread {
        println("Shutting down server ...")
        server.shutdown()
    })

    server.awaitTermination()
}

