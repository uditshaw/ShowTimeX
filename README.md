# ShowTimeX

A production-grade Android movie discovery and booking platform demonstrating modern Android development best practices.

## 🎯 Project Goals

This project showcases:
- **MVVM Architecture** with Clean Architecture principles
- **Repository Pattern** for data management
- **Dependency Injection** using Hilt
- **Offline-First Architecture** with Room Database
- **Reactive Programming** with Kotlin Coroutines and StateFlow
- **Modern UI** with Jetpack Compose and Material 3
- **Comprehensive Testing** with JUnit, MockK, and Turbine
- **Scalable Code Organization** with multi-module architecture

## 🏗️ Architecture

### Clean Architecture Layers

```
┌─────────────────────────────────────────┐
│         Presentation Layer              │
│    (Compose UI, ViewModels)             │
├─────────────────────────────────────────┤
│          Domain Layer                   │
│    (Use Cases, Domain Models)           │
├─────────────────────────────────────────┤
│           Data Layer                    │
│  (Repositories, Data Sources, DTOs)     │
├─────────────────────────────────────────┤
│           Core Layer                    │
│   (Network, Database, Utilities)        │
└─────────────────────────────────────────┘
```

### Module Structure

```
ShowTimeX/
├── app/                          # Application module
│   └── src/main/java/com/showtimex/app/
│       ├── ShowTimeXApplication.kt
│       ├── MainActivity.kt
│       └── ui/theme/
├── core/
│   ├── network/                  # Networking infrastructure
│   │   └── src/main/java/com/showtimex/core/network/
│   │       ├── di/              # Network DI module
│   │       ├── model/           # Network result wrappers
│   │       └── interceptor/     # OkHttp interceptors
│   ├── database/                 # Database infrastructure
│   │   └── src/main/java/com/showtimex/core/database/
│   │       ├── di/              # Database DI module
│   │       ├── dao/             # Room DAOs
│   │       ├── entity/          # Room entities
│   │       └── converters/      # Type converters
│   └── common/                   # Common utilities
│       └── src/main/java/com/showtimex/core/common/
│           ├── extensions/      # Extension functions
│           └── util/            # Utility classes
└── buildSrc/                     # Build configuration
    └── src/main/kotlin/
        ├── BuildConfig.kt
        └── AndroidConfig.kt
```

## 🛠️ Technology Stack

### Core
- **Language:** Kotlin
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 36

### UI
- **Jetpack Compose** - Modern declarative UI
- **Material 3** - Latest Material Design
- **Navigation Compose** - Type-safe navigation

### Architecture
- **Hilt** - Dependency injection
- **ViewModel** - UI state management
- **StateFlow** - Reactive state management
- **Coroutines** - Asynchronous programming

### Networking
- **Retrofit** - REST API client
- **OkHttp** - HTTP client
- **Moshi** - JSON parsing

### Database
- **Room** - Local persistence
- **Room Paging** - Database pagination support

### Image Loading
- **Coil** - Image loading library

### Testing
- **JUnit** - Unit testing framework
- **MockK** - Mocking library
- **Turbine** - Flow testing
- **Truth** - Assertion library

### Other
- **Timber** - Logging
- **Paging 3** - Pagination library

## 📦 Build Configuration

### Version Catalog
Dependencies are managed using Gradle Version Catalogs (`gradle/libs.versions.toml`).

### BuildSrc
Shared build configuration is centralized in `buildSrc` module:
- `BuildConfig.kt` - App configuration constants
- `AndroidConfig.kt` - Common Android configuration

### ProGuard
Production-ready ProGuard rules are configured for:
- Retrofit & OkHttp
- Moshi
- Room
- Hilt
- Coroutines

## 🚀 Getting Started

### Prerequisites
- Android Studio Ladybug | 2024.1.1 or newer
- JDK 11 or higher
- Android SDK 36

### Setup
1. Clone the repository
2. Open in Android Studio
3. Add your TMDB API key in `core/common/util/Constants.kt`:
   ```kotlin
   const val API_KEY = "your_api_key_here"
   ```
4. Sync Gradle files
5. Run the app

## 🧪 Testing

### Running Tests
```bash
# Unit tests
./gradlew test

# Instrumentation tests
./gradlew connectedAndroidTest

# All tests
./gradlew testDebugUnitTest connectedDebugAndroidTest
```

## 📋 Development Phases

### ✅ Phase 0: Project Setup & Core Infrastructure (COMPLETED)
- Multi-module architecture setup
- Hilt dependency injection
- Network module with Retrofit
- Database module with Room foundation
- Common utilities module
- BuildSrc configuration
- ProGuard rules

### 🔜 Upcoming Phases
- Phase 1: Core Layer - Network & Database Foundation
- Phase 2: Data Layer - Movies Feature Foundation
- Phase 3: Domain Layer - Movies Use Cases
- Phase 4: Presentation Layer - Movies List Screen
- Phase 5: Search & Movie Details Feature
- Phase 6: Pagination Implementation
- Phase 7: Watchlist Feature
- Phase 8: Showtimes & Seat Selection
- Phase 9: Testing Implementation
- Phase 10: Polish, Optimization & Documentation

## 📝 Code Style

This project follows:
- [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- [Android Kotlin Style Guide](https://developer.android.com/kotlin/style-guide)
- SOLID principles
- Clean Architecture principles

## 🔧 Build Variants

### Debug
- Minification: Disabled
- Application ID suffix: `.debug`
- Version name suffix: `-debug`
- Logging: Enabled

### Release
- Minification: Enabled
- Shrink resources: Enabled
- ProGuard: Enabled
- Logging: Disabled (production builds)

## 📱 Features (Planned)

- Browse popular movies
- Search movies
- View movie details (cast, crew, ratings)
- Offline-first data access
- Watchlist management
- Showtime selection
- Seat selection
- Booking simulation
- Pagination for large datasets

## 🤝 Contributing

This is a demonstration project. Contributions are welcome for learning purposes.

## 📄 License

This project is for educational and portfolio purposes.

---

**Built with ❤️ using modern Android development practices**
