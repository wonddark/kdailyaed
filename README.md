# DailyAED

A personal finance tracking app for Android and iOS built with Kotlin Multiplatform and Compose Multiplatform. It lets users log and review daily income, expenses, and profit, with both per-day and monthly aggregate views.

## Goal

Track daily financial activity (income, expenses, profit) tied to a calendar date, store it in a Supabase backend, and surface daily and monthly summaries. Authentication is email/password via Supabase Auth.

## Architecture

```
UI Layer        Screens (Compose) + ViewModels (StateFlow / collectAsStateWithLifecycle)
Data Layer      ExternalRepository → ExternalDataSource (Supabase SDK)
Backend         Supabase (Postgres via postgrest-kt, Auth via auth-kt)
```

**Screen flow**

```
Initial → (session check)
  ├─ Authenticated   → Summary
  ├─ Not signed in   → Welcome → Login / Register → Summary
  └─ Refresh failure → Login

Summary ──► History
```

**Module layout**

| Path | Purpose |
|---|---|
| `composeApp/src/commonMain` | Shared Kotlin + Compose code (all platforms) |
| `composeApp/src/androidMain` | Android-specific wiring (Ktor Android engine) |
| `composeApp/src/iosMain` | iOS-specific wiring (Ktor Darwin engine) |
| `iosApp/` | Xcode entry point for the iOS app |

**Key classes**

- `ExternalDataSource` — wraps the Supabase client; owns all network calls and session flow
- `ExternalRepository` — thin facade over `ExternalDataSource`; single global instance
- `SummaryViewModel` / `HistoryViewModel` / `AuthVM` — screen-scoped ViewModels
- `App.kt` — root composable; wires `NavHost` and reacts to session status changes

## Main Dependencies

| Dependency | Version | Role |
|---|---|---|
| Kotlin Multiplatform | 2.3.10 | Shared code across Android & iOS |
| Compose Multiplatform | 1.10.1 | Shared declarative UI |
| Material3 | 1.10.0-alpha05 | Design system |
| AndroidX Navigation Compose | 2.9.2 | Screen navigation |
| Ktor | 3.4.0 | HTTP client (Android + Darwin engines) |
| Supabase BOM | 3.3.0 | Backend — Postgres (postgrest-kt) + Auth (auth-kt) |
| kotlinx-datetime | 0.7.1 | Date parsing and formatting in common code |
| kotlinx-serialization | (Kotlin 2.3.10) | JSON serialization for Supabase payloads |
| ktlint | 14.0.1 | Code style linting |

## Local Setup

1. Create `local.properties` in the project root:
   ```properties
   project.url=https://<your-supabase-project>.supabase.co
   project.key=<your-supabase-anon-key>
   ```
2. Ensure a `records` table exists in Supabase with columns: `id`, `date`, `income`, `expenses`, `profit`, `notes`.

## Build & Run

**Android**
```shell
# macOS / Linux
./gradlew :composeApp:assembleDebug

# Windows
.\gradlew.bat :composeApp:assembleDebug
```

**iOS** — open `/iosApp` in Xcode and run, or use the IDE run configuration.

Release builds produce per-ABI APKs (`armeabi-v7a`, `arm64-v8a`, `x86`, `x86_64`) with code minification enabled.
