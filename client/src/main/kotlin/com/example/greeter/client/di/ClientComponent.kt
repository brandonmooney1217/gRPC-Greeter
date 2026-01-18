package com.example.greeter.client.di

import dagger.Component
import javax.inject.Singleton
import com.example.greeter.client.di.ClientModule

@Singleton
@Component(modules = [ClientModule::class])
interface ClientComponent {
    fun client(): com.example.greeter.client.GreeterClient
}
