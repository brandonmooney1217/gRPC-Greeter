package com.example.greeter.client.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class ClientModule_ProvidePortFactory implements Factory<Integer> {
  private final ClientModule module;

  public ClientModule_ProvidePortFactory(ClientModule module) {
    this.module = module;
  }

  @Override
  public Integer get() {
    return providePort(module);
  }

  public static ClientModule_ProvidePortFactory create(ClientModule module) {
    return new ClientModule_ProvidePortFactory(module);
  }

  public static int providePort(ClientModule instance) {
    return instance.providePort();
  }
}
