package com.example.greeter.client

import com.example.greeter.GreeterGrpcKt.GreeterCoroutineStub
import com.example.greeter.HelloRequest
import javax.inject.Inject

class GreeterClient @Inject constructor(
    private val stub: GreeterCoroutineStub
) {
    suspend fun greet(name: String) {
        val request = HelloRequest
                .newBuilder()
                .setName(name)
                .build()
        val response = stub.sayHello(request)
        println("Received: ${response.message}")
    }
}
