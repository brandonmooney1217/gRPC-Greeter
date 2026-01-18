# Kotlin + gRPC + Dagger 2 Learning Project

A hands-on project to learn Kotlin, gRPC, and Dagger 2 dependency injection.

## Project Structure

```
greeter-grpc-dagger/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── protos/
│   ├── build.gradle.kts
│   └── src/main/proto/greeter.proto
├── server/
│   ├── build.gradle.kts
│   └── src/main/kotlin/com/example/greeter/server/
│       ├── Main.kt
│       ├── di/ServerComponent.kt
│       ├── di/ServerModule.kt
│       └── service/GreeterService.kt
└── client/
    ├── build.gradle.kts
    └── src/main/kotlin/com/example/greeter/client/
        ├── Main.kt
        ├── di/ClientComponent.kt
        ├── di/ClientModule.kt
        └── GreeterClient.kt
```

---

## Step 1: Project Scaffolding

### 1.1 Create settings.gradle.kts

```kotlin
rootProject.name = "greeter-grpc-dagger"

include("protos", "server", "client")
```

### 1.2 Create gradle.properties

```properties
kotlin.code.style=official
org.gradle.jvmargs=-Xmx1024m
```

### 1.3 Create root build.gradle.kts

```kotlin
plugins {
    kotlin("jvm") version "1.9.22" apply false
    kotlin("kapt") version "1.9.22" apply false
    id("com.google.protobuf") version "0.9.4" apply false
}

allprojects {
    repositories {
        mavenCentral()
    }
}
```

### 1.4 Initialize Gradle Wrapper

```bash
gradle wrapper --gradle-version 8.5
```

---

## Step 2: Proto Module

### 2.1 Create protos/build.gradle.kts

```kotlin
plugins {
    kotlin("jvm") version "1.9.22"
    id("com.google.protobuf") version "0.9.4"
}

dependencies {
    implementation("io.grpc:grpc-kotlin-stub:1.4.1")
    implementation("io.grpc:grpc-protobuf:1.60.0")
    implementation("com.google.protobuf:protobuf-kotlin:3.25.1")
}

protobuf {
    protoc {
        artifact = "com.google.protobuf:protoc:3.25.1"
    }
    plugins {
        create("grpc") {
            artifact = "io.grpc:protoc-gen-grpc-java:1.60.0"
        }
        create("grpckt") {
            artifact = "io.grpc:protoc-gen-grpc-kotlin:1.4.1:jdk8@jar"
        }
    }
    generateProtoTasks {
        all().forEach {
            it.plugins {
                create("grpc")
                create("grpckt")
            }
            it.builtins {
                create("kotlin")
            }
        }
    }
}
```

### 2.2 Create protos/src/main/proto/greeter.proto

```protobuf
syntax = "proto3";

package greeter;

option java_multiple_files = true;
option java_package = "com.example.greeter";

service Greeter {
  rpc SayHello (HelloRequest) returns (HelloReply);
  rpc SayHelloAgain (HelloRequest) returns (HelloReply);
}

message HelloRequest {
  string name = 1;
}

message HelloReply {
  string message = 1;
}
```

### 2.3 Build to generate stubs

```bash
./gradlew :protos:build
```

This generates:
- `GreeterGrpcKt` - Kotlin coroutine stubs
- `HelloRequest`, `HelloReply` - Message classes
- `helloRequest { }`, `helloReply { }` - Kotlin DSL builders

---

## Step 3: Server Module

### 3.1 Create server/build.gradle.kts

```kotlin
plugins {
    kotlin("jvm") version "1.9.22"
    kotlin("kapt") version "1.9.22"
    application
}

application {
    mainClass.set("com.example.greeter.server.MainKt")
}

dependencies {
    implementation(project(":protos"))

    // gRPC
    implementation("io.grpc:grpc-kotlin-stub:1.4.1")
    implementation("io.grpc:grpc-netty-shaded:1.60.0")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    // Dagger
    implementation("com.google.dagger:dagger:2.50")
    kapt("com.google.dagger:dagger-compiler:2.50")
}
```

### 3.2 Create GreeterService.kt

**Path:** `server/src/main/kotlin/com/example/greeter/server/service/GreeterService.kt`

```kotlin
package com.example.greeter.server.service

import com.example.greeter.GreeterGrpcKt
import com.example.greeter.HelloReply
import com.example.greeter.HelloRequest
import com.example.greeter.helloReply
import javax.inject.Inject

class GreeterService @Inject constructor() : GreeterGrpcKt.GreeterCoroutineImplBase() {

    override suspend fun sayHello(request: HelloRequest): HelloReply {
        return helloReply {
            message = "Hello, ${request.name}!"
        }
    }

    override suspend fun sayHelloAgain(request: HelloRequest): HelloReply {
        return helloReply {
            message = "Hello again, ${request.name}!"
        }
    }
}
```

**Key Concepts:**
- `@Inject constructor()` - Dagger can create this class
- `suspend fun` - Kotlin coroutine, non-blocking
- `helloReply { }` - Kotlin DSL builder for protobuf message

### 3.3 Create ServerModule.kt

**Path:** `server/src/main/kotlin/com/example/greeter/server/di/ServerModule.kt`

```kotlin
package com.example.greeter.server.di

import com.example.greeter.server.service.GreeterService
import dagger.Module
import dagger.Provides
import io.grpc.Server
import io.grpc.ServerBuilder
import javax.inject.Named
import javax.inject.Singleton

@Module
class ServerModule {

    @Provides
    @Named("port")
    fun providePort(): Int = 50051

    @Provides
    @Singleton
    fun provideServer(
        @Named("port") port: Int,
        greeterService: GreeterService
    ): Server {
        return ServerBuilder
            .forPort(port)
            .addService(greeterService)
            .build()
    }
}
```

**Key Concepts:**
- `@Module` - Contains provider methods
- `@Provides` - Method provides a dependency
- `@Singleton` - Only one instance created
- `@Named` - Distinguish between same-type dependencies

### 3.4 Create ServerComponent.kt

**Path:** `server/src/main/kotlin/com/example/greeter/server/di/ServerComponent.kt`

```kotlin
package com.example.greeter.server.di

import dagger.Component
import io.grpc.Server
import javax.inject.Singleton

@Singleton
@Component(modules = [ServerModule::class])
interface ServerComponent {
    fun server(): Server
}
```

**Key Concepts:**
- `@Component` - Entry point to the dependency graph
- Dagger generates `DaggerServerComponent` implementation

### 3.5 Create Main.kt

**Path:** `server/src/main/kotlin/com/example/greeter/server/Main.kt`

```kotlin
package com.example.greeter.server

import com.example.greeter.server.di.DaggerServerComponent

fun main() {
    val component = DaggerServerComponent.create()
    val server = component.server()

    server.start()
    println("Server started on port 50051")

    Runtime.getRuntime().addShutdownHook(Thread {
        println("Shutting down server...")
        server.shutdown()
    })

    server.awaitTermination()
}
```

---

## Step 4: Client Module

### 4.1 Create client/build.gradle.kts

```kotlin
plugins {
    kotlin("jvm") version "1.9.22"
    kotlin("kapt") version "1.9.22"
    application
}

application {
    mainClass.set("com.example.greeter.client.MainKt")
}

dependencies {
    implementation(project(":protos"))

    // gRPC
    implementation("io.grpc:grpc-kotlin-stub:1.4.1")
    implementation("io.grpc:grpc-netty-shaded:1.60.0")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    // Dagger
    implementation("com.google.dagger:dagger:2.50")
    kapt("com.google.dagger:dagger-compiler:2.50")
}
```

### 4.2 Create GreeterClient.kt

**Path:** `client/src/main/kotlin/com/example/greeter/client/GreeterClient.kt`

```kotlin
package com.example.greeter.client

import com.example.greeter.GreeterGrpcKt.GreeterCoroutineStub
import com.example.greeter.helloRequest
import javax.inject.Inject

class GreeterClient @Inject constructor(
    private val stub: GreeterCoroutineStub
) {
    suspend fun greet(name: String) {
        val request = helloRequest { this.name = name }

        val response = stub.sayHello(request)
        println("Response: ${response.message}")

        val againResponse = stub.sayHelloAgain(request)
        println("Response: ${againResponse.message}")
    }
}
```

### 4.3 Create ClientModule.kt

**Path:** `client/src/main/kotlin/com/example/greeter/client/di/ClientModule.kt`

```kotlin
package com.example.greeter.client.di

import com.example.greeter.GreeterGrpcKt.GreeterCoroutineStub
import dagger.Module
import dagger.Provides
import io.grpc.ManagedChannel
import io.grpc.ManagedChannelBuilder
import javax.inject.Singleton

@Module
class ClientModule {

    @Provides
    @Singleton
    fun provideChannel(): ManagedChannel {
        return ManagedChannelBuilder
            .forAddress("localhost", 50051)
            .usePlaintext()
            .build()
    }

    @Provides
    @Singleton
    fun provideGreeterStub(channel: ManagedChannel): GreeterCoroutineStub {
        return GreeterCoroutineStub(channel)
    }
}
```

### 4.4 Create ClientComponent.kt

**Path:** `client/src/main/kotlin/com/example/greeter/client/di/ClientComponent.kt`

```kotlin
package com.example.greeter.client.di

import com.example.greeter.client.GreeterClient
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [ClientModule::class])
interface ClientComponent {
    fun client(): GreeterClient
}
```

### 4.5 Create Main.kt

**Path:** `client/src/main/kotlin/com/example/greeter/client/Main.kt`

```kotlin
package com.example.greeter.client

import com.example.greeter.client.di.DaggerClientComponent
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val component = DaggerClientComponent.create()
    val client = component.client()

    client.greet("World")
}
```

---

## Step 5: Build & Run

### Build everything
```bash
./gradlew build
```

### Run server (Terminal 1)
```bash
./gradlew :server:run
```

### Run client (Terminal 2)
```bash
./gradlew :client:run
```

### Expected output

**Server:**
```
Server started on port 50051
```

**Client:**
```
Response: Hello, World!
Response: Hello again, World!
```

---

## Key Learning Points

### Kotlin
- `suspend fun` - Coroutine function, can be paused/resumed
- `runBlocking { }` - Bridge between blocking and coroutine world
- DSL builders like `helloRequest { }` - Kotlin-style object creation

### gRPC
- `.proto` files define service contract
- Code generation creates stubs and message classes
- `GreeterCoroutineImplBase` - Server-side base class
- `GreeterCoroutineStub` - Client-side stub for making calls

### Dagger 2
- `@Inject constructor()` - Request Dagger to provide dependencies
- `@Module` - Class containing `@Provides` methods
- `@Provides` - Method that creates a dependency
- `@Component` - Interface defining what dependencies are exposed
- `@Singleton` - Single instance per component
- `DaggerXxxComponent` - Generated implementation

---

## Troubleshooting

### "DaggerServerComponent not found"
Run `./gradlew build` - Dagger generates code at compile time

### Proto classes not found
Run `./gradlew :protos:build` first

### Port already in use
Kill existing process: `lsof -ti:50051 | xargs kill`
