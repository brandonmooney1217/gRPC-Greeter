package com.example.greeter.server.di

import com.example.greeter.server.service.GreeterServiceImpl
import dagger.Module
import dagger.Provides
import io.grpc.Server
import io.grpc.ServerBuilder
import io.grpc.protobuf.services.ProtoReflectionService
import javax.inject.Named
import javax.inject.Singleton

@Module
class ServerModule {

    @Provides
    @Named("port")
    fun providePort(): Int = 50051

    @Provides
    @Singleton
    fun provideServer(
        @Named("port") port: Int,
        greeterService: GreeterServiceImpl
    ): Server {
        return ServerBuilder.forPort(port)
            .addService(greeterService)
            .addService(ProtoReflectionService.newInstance())
            .build()
    }
}
