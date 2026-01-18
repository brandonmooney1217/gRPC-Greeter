package com.example.greeter.server.di

import dagger.Component
import io.grpc.Server
import javax.inject.Singleton

@Singleton
@Component(modules = [ServerModule::class])
interface ServerComponent {
    fun server(): Server
}
