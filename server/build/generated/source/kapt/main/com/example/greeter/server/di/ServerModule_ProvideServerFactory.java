package com.example.greeter.server.di;

import com.example.greeter.server.service.GreeterServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.grpc.Server;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("javax.inject.Named")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class ServerModule_ProvideServerFactory implements Factory<Server> {
  private final ServerModule module;

  private final Provider<Integer> portProvider;

  private final Provider<GreeterServiceImpl> greeterServiceProvider;

  public ServerModule_ProvideServerFactory(ServerModule module, Provider<Integer> portProvider,
      Provider<GreeterServiceImpl> greeterServiceProvider) {
    this.module = module;
    this.portProvider = portProvider;
    this.greeterServiceProvider = greeterServiceProvider;
  }

  @Override
  public Server get() {
    return provideServer(module, portProvider.get(), greeterServiceProvider.get());
  }

  public static ServerModule_ProvideServerFactory create(ServerModule module,
      Provider<Integer> portProvider, Provider<GreeterServiceImpl> greeterServiceProvider) {
    return new ServerModule_ProvideServerFactory(module, portProvider, greeterServiceProvider);
  }

  public static Server provideServer(ServerModule instance, int port,
      GreeterServiceImpl greeterService) {
    return Preconditions.checkNotNullFromProvides(instance.provideServer(port, greeterService));
  }
}
