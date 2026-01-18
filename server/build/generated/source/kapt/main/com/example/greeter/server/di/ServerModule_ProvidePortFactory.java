package com.example.greeter.server.di;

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
public final class ServerModule_ProvidePortFactory implements Factory<Integer> {
  private final ServerModule module;

  public ServerModule_ProvidePortFactory(ServerModule module) {
    this.module = module;
  }

  @Override
  public Integer get() {
    return providePort(module);
  }

  public static ServerModule_ProvidePortFactory create(ServerModule module) {
    return new ServerModule_ProvidePortFactory(module);
  }

  public static int providePort(ServerModule instance) {
    return instance.providePort();
  }
}
