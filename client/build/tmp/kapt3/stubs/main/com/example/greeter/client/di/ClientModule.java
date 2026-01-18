package com.example.greeter.client.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007\u00a8\u0006\u000b"}, d2 = {"Lcom/example/greeter/client/di/ClientModule;", "", "()V", "provideManagedChannel", "Lio/grpc/ManagedChannel;", "port", "", "providePort", "providesGreeterCoroutineStub", "Lcom/example/greeter/GreeterGrpcKt$GreeterCoroutineStub;", "channel", "client"})
public final class ClientModule {
    
    public ClientModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Named(value = "port")
    public final int providePort() {
        return 0;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final io.grpc.ManagedChannel provideManagedChannel(@javax.inject.Named(value = "port")
    int port) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.example.greeter.GreeterGrpcKt.GreeterCoroutineStub providesGreeterCoroutineStub(@org.jetbrains.annotations.NotNull()
    io.grpc.ManagedChannel channel) {
        return null;
    }
}