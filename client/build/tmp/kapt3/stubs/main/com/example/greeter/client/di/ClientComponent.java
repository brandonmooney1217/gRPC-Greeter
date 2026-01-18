package com.example.greeter.client.di;

@javax.inject.Singleton()
@dagger.Component(modules = {com.example.greeter.client.di.ClientModule.class})
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0002"}, d2 = {"Lcom/example/greeter/client/di/ClientComponent;", "", "client", "Lcom/example/greeter/client/GreeterClient;"})
public abstract interface ClientComponent {
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.greeter.client.GreeterClient client();
}