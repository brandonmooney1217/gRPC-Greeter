package com.example.greeter.client;

import com.example.greeter.GreeterGrpcKt;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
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
public final class GreeterClient_Factory implements Factory<GreeterClient> {
  private final Provider<GreeterGrpcKt.GreeterCoroutineStub> stubProvider;

  public GreeterClient_Factory(Provider<GreeterGrpcKt.GreeterCoroutineStub> stubProvider) {
    this.stubProvider = stubProvider;
  }

  @Override
  public GreeterClient get() {
    return newInstance(stubProvider.get());
  }

  public static GreeterClient_Factory create(
      Provider<GreeterGrpcKt.GreeterCoroutineStub> stubProvider) {
    return new GreeterClient_Factory(stubProvider);
  }

  public static GreeterClient newInstance(GreeterGrpcKt.GreeterCoroutineStub stub) {
    return new GreeterClient(stub);
  }
}
