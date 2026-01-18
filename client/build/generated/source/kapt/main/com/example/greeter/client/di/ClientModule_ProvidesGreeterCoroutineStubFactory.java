package com.example.greeter.client.di;

import com.example.greeter.GreeterGrpcKt;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.grpc.ManagedChannel;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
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
public final class ClientModule_ProvidesGreeterCoroutineStubFactory implements Factory<GreeterGrpcKt.GreeterCoroutineStub> {
  private final ClientModule module;

  private final Provider<ManagedChannel> channelProvider;

  public ClientModule_ProvidesGreeterCoroutineStubFactory(ClientModule module,
      Provider<ManagedChannel> channelProvider) {
    this.module = module;
    this.channelProvider = channelProvider;
  }

  @Override
  public GreeterGrpcKt.GreeterCoroutineStub get() {
    return providesGreeterCoroutineStub(module, channelProvider.get());
  }

  public static ClientModule_ProvidesGreeterCoroutineStubFactory create(ClientModule module,
      Provider<ManagedChannel> channelProvider) {
    return new ClientModule_ProvidesGreeterCoroutineStubFactory(module, channelProvider);
  }

  public static GreeterGrpcKt.GreeterCoroutineStub providesGreeterCoroutineStub(
      ClientModule instance, ManagedChannel channel) {
    return Preconditions.checkNotNullFromProvides(instance.providesGreeterCoroutineStub(channel));
  }
}
