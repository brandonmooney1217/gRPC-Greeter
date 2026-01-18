package com.example.greeter.server.service

import com.example.greeter.GreeterGrpcKt
import com.example.greeter.HelloReply
import com.example.greeter.HelloRequest
import javax.inject.Inject

class GreeterServiceImpl @Inject constructor() : GreeterGrpcKt.GreeterCoroutineImplBase() {

    override suspend fun sayHello(request: HelloRequest): HelloReply {
        val message = "Hello, ${request.name}!"
        return HelloReply.newBuilder().setMessage(message).build()
    }
}
