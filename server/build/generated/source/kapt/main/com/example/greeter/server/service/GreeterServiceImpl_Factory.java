package com.example.greeter.server.service;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class GreeterServiceImpl_Factory implements Factory<GreeterServiceImpl> {
  @Override
  public GreeterServiceImpl get() {
    return newInstance();
  }

  public static GreeterServiceImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GreeterServiceImpl newInstance() {
    return new GreeterServiceImpl();
  }

  private static final class InstanceHolder {
    private static final GreeterServiceImpl_Factory INSTANCE = new GreeterServiceImpl_Factory();
  }
}
