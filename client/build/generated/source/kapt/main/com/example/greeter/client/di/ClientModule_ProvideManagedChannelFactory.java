package com.example.greeter.client.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.grpc.ManagedChannel;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class ClientModule_ProvideManagedChannelFactory implements Factory<ManagedChannel> {
  private final ClientModule module;

  private final Provider<Integer> portProvider;

  public ClientModule_ProvideManagedChannelFactory(ClientModule module,
      Provider<Integer> portProvider) {
    this.module = module;
    this.portProvider = portProvider;
  }

  @Override
  public ManagedChannel get() {
    return provideManagedChannel(module, portProvider.get());
  }

  public static ClientModule_ProvideManagedChannelFactory create(ClientModule module,
      Provider<Integer> portProvider) {
    return new ClientModule_ProvideManagedChannelFactory(module, portProvider);
  }

  public static ManagedChannel provideManagedChannel(ClientModule instance, int port) {
    return Preconditions.checkNotNullFromProvides(instance.provideManagedChannel(port));
  }
}
