package com.example.greeter.server.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u001a\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007\u00a8\u0006\n"}, d2 = {"Lcom/example/greeter/server/di/ServerModule;", "", "()V", "providePort", "", "provideServer", "Lio/grpc/Server;", "port", "greeterService", "Lcom/example/greeter/server/service/GreeterServiceImpl;", "server"})
public final class ServerModule {
    
    public ServerModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Named(value = "port")
    public final int providePort() {
        return 0;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final io.grpc.Server provideServer(@javax.inject.Named(value = "port")
    int port, @org.jetbrains.annotations.NotNull()
    com.example.greeter.server.service.GreeterServiceImpl greeterService) {
        return null;
    }
}