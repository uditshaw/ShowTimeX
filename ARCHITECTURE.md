# ShowTimeX Architecture - Phase 0

## Current Project Structure

```
ShowTimeX/
│
├── app/                                    # Application Module
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/showtimex/app/
│   │   │   │   ├── ShowTimeXApplication.kt    # @HiltAndroidApp
│   │   │   │   ├── MainActivity.kt            # @AndroidEntryPoint
│   │   │   │   └── ui/theme/
│   │   │   │       ├── Color.kt
│   │   │   │       ├── Theme.kt
│   │   │   │       └── Type.kt
│   │   │   ├── AndroidManifest.xml
│   │   │   └── res/
│   │   ├── test/                          # Unit tests
│   │   └── androidTest/                   # Instrumentation tests
│   ├── build.gradle.kts
│   └── proguard-rules.pro
│
├── core/                                   # Core Infrastructure
│   │
│   ├── network/                            # Network Module
│   │   ├── src/main/java/com/showtimex/core/network/
│   │   │   ├── di/
│   │   │   │   └── NetworkModule.kt       # Retrofit, OkHttp DI
│   │   │   ├── model/
│   │   │   │   └── NetworkResult.kt       # Sealed class wrapper
│   │   │   └── interceptor/               # Future: Auth, Logging
│   │   ├── build.gradle.kts
│   │   ├── proguard-rules.pro
│   │   └── AndroidManifest.xml
│   │
│   ├── database/                           # Database Module
│   │   ├── src/main/java/com/showtimex/core/database/
│   │   │   ├── di/
│   │   │   │   └── DatabaseModule.kt      # Room DI (placeholder)
│   │   │   ├── dao/                       # Future: Room DAOs
│   │   │   ├── entity/                    # Future: Room entities
│   │   │   └── converters/                # Future: Type converters
│   │   ├── build.gradle.kts
│   │   ├── proguard-rules.pro
│   │   └── AndroidManifest.xml
│   │
│   └── common/                             # Common Module
│       ├── src/main/java/com/showtimex/core/common/
│       │   ├── extensions/
│       │   │   └── FlowExtensions.kt      # Resource wrapper, asResource()
│       │   └── util/
│       │       ├── Constants.kt           # App constants
│       │       └── DispatcherProvider.kt  # Coroutine dispatchers
│       ├── build.gradle.kts
│       ├── proguard-rules.pro
│       └── AndroidManifest.xml
│
├── buildSrc/                               # Build Configuration
│   ├── src/main/kotlin/
│   │   ├── BuildConfig.kt                 # App version, SDK versions
│   │   └── AndroidConfig.kt               # Shared Android config
│   └── build.gradle.kts
│
├── gradle/
│   └── libs.versions.toml                 # Version Catalog
│
├── build.gradle.kts                        # Root build file
├── settings.gradle.kts                     # Module configuration
├── gradle.properties
├── .gitignore
└── README.md
```

## Dependency Graph

```
┌─────────────────────────────────────────────────────────────┐
│                        app module                           │
│                                                             │
│  - ShowTimeXApplication (@HiltAndroidApp)                   │
│  - MainActivity (@AndroidEntryPoint)                        │
│  - Compose UI with Material 3 theme                        │
│  - Navigation setup (prepared)                             │
└─────────────┬───────────────┬───────────────┬──────────────┘
              │               │               │
              ▼               ▼               ▼
     ┌────────────────┐ ┌──────────┐ ┌────────────────┐
     │ core:network   │ │core:db   │ │ core:common    │
     │                │ │          │ │                │
     │ - Retrofit     │ │ - Room   │ │ - Extensions   │
     │ - OkHttp       │ │ - DAOs   │ │ - Constants    │
     │ - Moshi        │ │ - Entity │ │ - Dispatchers  │
     │ - NetworkResult│ │          │ │ - Resource     │
     └────────────────┘ └──────────┘ └────────────────┘
```

## Hilt Dependency Injection Setup

### Application Level
```kotlin
@HiltAndroidApp
class ShowTimeXApplication : Application()
```

### Activity Level
```kotlin
@AndroidEntryPoint
class MainActivity : ComponentActivity()
```

### Modules Installed
1. **NetworkModule** (`@InstallIn(SingletonComponent::class)`)
   - Provides Retrofit
   - Provides OkHttpClient with logging
   - Provides Moshi

2. **DatabaseModule** (`@InstallIn(SingletonComponent::class)`)
   - Placeholder for Room database (Phase 1)

## Key Architectural Decisions

### 1. Multi-Module Architecture
- **Why:** Separation of concerns, faster build times, better testability
- **Benefit:** Each module has clear boundaries and responsibilities

### 2. Version Catalog (libs.versions.toml)
- **Why:** Centralized dependency management
- **Benefit:** Single source of truth, easier updates, type-safe accessors

### 3. BuildSrc Module
- **Why:** Share build configuration across modules
- **Benefit:** Consistent configuration, reusable build logic

### 4. Offline-First Foundation
- **Why:** Better UX, works without internet
- **Benefit:** Room as single source of truth (to be implemented)

### 5. Hilt for DI
- **Why:** Compile-time validation, Android lifecycle aware
- **Benefit:** Less boilerplate than Dagger, better than Koin for large projects

### 6. Sealed Classes for State
- **Why:** Type-safe state management (NetworkResult, Resource)
- **Benefit:** Exhaustive when expressions, compiler guarantees

## Data Flow Pattern (Established)

```
┌──────────────────────────────────────────────────────────┐
│                        Future Flow                       │
└──────────────────────────────────────────────────────────┘

UI (Compose)
    ↓ observes StateFlow
ViewModel
    ↓ calls
UseCase
    ↓ executes business logic
Repository (interface in domain)
    ↓ coordinates
RemoteDataSource + LocalDataSource (in data layer)
    ↓ uses
Retrofit API ← → Room Database
```

## Next Phase Preview

**Phase 1: Core Layer - Network & Database Foundation**
- Complete Movie API service
- Create Room database with Movie entities
- Implement DTOs and mappers
- Set up base repository pattern
- Configure error handling

