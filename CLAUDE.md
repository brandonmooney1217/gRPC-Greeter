# Kotlin + gRPC + Dagger 2

## Project Structure

```
greeter-grpc-dagger/
├── protos/          # Proto definitions + code generation
├── server/          # gRPC server with Dagger DI
└── client/          # gRPC client with Dagger DI
```

## Build & Run

```bash
./gradlew build                 # Build all
./gradlew :server:run           # Start server (Terminal 1)
./gradlew :client:run           # Run client (Terminal 2)
```

## Test with grpcurl

```bash
grpcurl -plaintext -d '{"name": "World"}' localhost:50051 greeter.Greeter/SayHello
```

## Key Concepts

**Kotlin:** `suspend fun`, `runBlocking { }`, `?.` / `?:`

**gRPC:** `.proto` → generates `GreeterCoroutineImplBase` (server) + `GreeterCoroutineStub` (client)

**Dagger:** `@Module` + `@Provides` → `@Component` → `@Inject constructor`

## Troubleshooting

- **DaggerXxxComponent not found:** Run `./gradlew build`
- **Port in use:** `lsof -ti:50051 | xargs kill`
