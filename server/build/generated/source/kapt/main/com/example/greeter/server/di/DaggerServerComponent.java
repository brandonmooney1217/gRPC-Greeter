package com.example.greeter.server.di;

import com.example.greeter.server.service.GreeterServiceImpl_Factory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import io.grpc.Server;
import javax.annotation.processing.Generated;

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
public final class DaggerServerComponent {
  private DaggerServerComponent() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static ServerComponent create() {
    return new Builder().build();
  }

  public static final class Builder {
    private ServerModule serverModule;

    private Builder() {
    }

    public Builder serverModule(ServerModule serverModule) {
      this.serverModule = Preconditions.checkNotNull(serverModule);
      return this;
    }

    public ServerComponent build() {
      if (serverModule == null) {
        this.serverModule = new ServerModule();
      }
      return new ServerComponentImpl(serverModule);
    }
  }

  private static final class ServerComponentImpl implements ServerComponent {
    private final ServerComponentImpl serverComponentImpl = this;

    private Provider<Integer> providePortProvider;

    private Provider<Server> provideServerProvider;

    private ServerComponentImpl(ServerModule serverModuleParam) {

      initialize(serverModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ServerModule serverModuleParam) {
      this.providePortProvider = ServerModule_ProvidePortFactory.create(serverModuleParam);
      this.provideServerProvider = DoubleCheck.provider(ServerModule_ProvideServerFactory.create(serverModuleParam, providePortProvider, GreeterServiceImpl_Factory.create()));
    }

    @Override
    public Server server() {
      return provideServerProvider.get();
    }
  }
}
