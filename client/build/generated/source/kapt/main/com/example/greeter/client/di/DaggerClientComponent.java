package com.example.greeter.client.di;

import com.example.greeter.GreeterGrpcKt;
import com.example.greeter.client.GreeterClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Preconditions;
import io.grpc.ManagedChannel;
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
public final class DaggerClientComponent {
  private DaggerClientComponent() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static ClientComponent create() {
    return new Builder().build();
  }

  public static final class Builder {
    private ClientModule clientModule;

    private Builder() {
    }

    public Builder clientModule(ClientModule clientModule) {
      this.clientModule = Preconditions.checkNotNull(clientModule);
      return this;
    }

    public ClientComponent build() {
      if (clientModule == null) {
        this.clientModule = new ClientModule();
      }
      return new ClientComponentImpl(clientModule);
    }
  }

  private static final class ClientComponentImpl implements ClientComponent {
    private final ClientModule clientModule;

    private final ClientComponentImpl clientComponentImpl = this;

    private ClientComponentImpl(ClientModule clientModuleParam) {
      this.clientModule = clientModuleParam;

    }

    private ManagedChannel managedChannel() {
      return ClientModule_ProvideManagedChannelFactory.provideManagedChannel(clientModule, clientModule.providePort());
    }

    private GreeterGrpcKt.GreeterCoroutineStub greeterCoroutineStub() {
      return ClientModule_ProvidesGreeterCoroutineStubFactory.providesGreeterCoroutineStub(clientModule, managedChannel());
    }

    @Override
    public GreeterClient client() {
      return new GreeterClient(greeterCoroutineStub());
    }
  }
}
