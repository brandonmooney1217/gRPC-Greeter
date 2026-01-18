package com.example.greeter.client.di

import com.example.greeter.GreeterGrpcKt
import dagger.Module
import dagger.Provides
import io.grpc.ManagedChannel
import javax.inject.Named
import javax.inject.Singleton

@Module
class ClientModule {

    @Provides
    @Named("port")
    fun providePort(): Int = 50051

    @Provides
    fun provideManagedChannel(@Named("port") port: Int): ManagedChannel {
        return io.grpc.ManagedChannelBuilder.forAddress("localhost", port)
            .usePlaintext()
            .build()
    }   

    @Provides 

    fun providesGreeterCoroutineStub(channel: ManagedChannel): GreeterGrpcKt.GreeterCoroutineStub {
        return GreeterGrpcKt.GreeterCoroutineStub(channel)
    }

}