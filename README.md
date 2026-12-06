# DevTrack 🚀 — Programming Hero Web Dev Syllabus Tracker

**DevTrack** is a modern, offline-first Android application built with **Kotlin** and **Jetpack Compose**. It is engineered to help learners systematically track, search, filter, and master the full **Programming Hero (Batch 14)** Web Development syllabus — covering **82 individual modules** across **Milestone -1 to Milestone 11**.

---

## ✨ Features

- 📚 **Comprehensive 82-Module Syllabus**:
  - **Priority 1 (Core Engine — 19 Modules)**: Must-do hands-on modules (Git, Tailwind, JS ES6, APIs, React, Next.js, Node/Express/MongoDB, BetterAuth, Stripe, Cursor AI, Claude Code, Agentic Dev).
  - **Priority 2 (Optional Bonus — 4 Modules)**: Deep-dive ES6, Context API, MongoDB operators, and Role-based Dashboard routing.
  - **Priority 3 (Basic Recap — 9 Modules)**: HTML, CSS, Responsive Grid/Flexbox, JS Basics, Conditionals, Loops, Objects, and Functions.
  - **Priority 4 (Skipped / Extra Modules — 39 Modules)**: Welcome module, HTML5/CSS3 projects, DOM, Payooo, English Janala, Rest Countries, Book Vibe, HeroUI, Destination CRUD, Hireloop project, Email sending, etc.
  - **Priority 5 (Assignments — 11 Modules)**: All 11 coursework assignments (A1 to A11).
- 🔍 **Real-Time Code & Topic Search**:
  - Instant search across video codes (e.g. `66-1`, `0-5`), titles, notes, and module names.
- 🎛️ **Advanced Filtering & Sorting**:
  - **Filter Chips**: `All`, `Priority 1 (Must Do)`, `Priority 2 (Optional)`, `Priority 3 (Recap)`, `Priority 4 (Skipped)`, `Priority 5 (Assignments)`, `Pending`, `Completed`.
  - **Sort Toggle**: Switch between `Sort: Milestone (-1 → 11)` (chronological) and `Sort: Priority (1 → 5)`.
  - **Milestone Filter Pills**: Quick filter by specific milestone (`Milestone: All`, `M-1`, `M0`, `M1` … `M11`).
- ⚡ **Interactive Dashboard**:
  - Overall progress tracking across all 82 modules.
  - Priority 1 Core Engine percentage and completion badge.
  - **"Continue Next Video"** quick-action banner with auto-scroll jump.
- 📝 **Per-Video Notes**:
  - Write, edit, or delete notes for any video.
- 💾 **Offline-First Persistence**:
  - Uses AndroidX **DataStore Preferences** to store video completion states and notes reliably without an internet connection.
- 🎨 **Havito Dark-Theme UI**:
  - High-contrast obsidian dark palette (`#09090B`) with vibrant Emerald (`#10B981`) accents and responsive tablet/phone layouts.

---

## 🛠️ Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **Architecture**: MVVM + Repository Pattern
- **Async & Reactive Data**: Kotlin Coroutines, StateFlow, Flow
- **Persistence**: AndroidX DataStore Preferences + Gson
- **Testing**: JUnit 4, Kotlinx Coroutines Test, Robolectric

---

## 📁 Project Structure

```
app/src/main/
├── java/com/example/
│   ├── data/
│   │   ├── CourseDataSource.kt      # Complete 82-module syllabus data
│   │   ├── CourseRepository.kt      # Reactive repository layer
│   │   └── ProgressDataStore.kt     # Offline DataStore persistence
│   ├── model/
│   │   └── CourseModels.kt          # Data classes, Priority, Filter, Sort enums
│   ├── ui/
│   │   ├── components/              # DashboardCard, ModuleCard, NoteEditorDialog, FilterAndSearchSection
│   │   ├── screens/
│   │   │   └── DevTrackScreen.kt    # Responsive Compact & Expanded Compose layouts
│   │   └── theme/                   # Emerald & Obsidian Dark Mode Palette
│   ├── viewmodel/
│   │   └── DevTrackViewModel.kt     # StateFlow UI state management & filtering logic
│   └── MainActivity.kt              # Edge-to-edge entry point
```

---

## 🚀 How to Run & Build

### Prerequisites
- [Android Studio Ladybug | 2024.2.1+](https://developer.android.com/studio) or newer
- JDK 11+
- Android SDK 36 (Min SDK 24)

### Building the Project
1. **Clone the Repository**:
   ```bash
   git clone https://github.com/hridoypalowan/devtrack.git
   cd devtrack
   ```
2. **Open in Android Studio**:
   Open Android Studio -> **File** -> **Open** -> Select the `devtrack` directory.
3. **Build APK**:
   Run the Gradle task in terminal or IDE:
   ```bash
   ./gradlew app:assembleDebug
   ```
   The APK will be generated at `app/build/outputs/apk/debug/app-debug.apk`.

4. **Run Unit Tests**:
   ```bash
   ./gradlew app:testDebugUnitTest
   ```

---

## 📄 License
This project is created for personal tracking and educational purposes following the Programming Hero Web Development curriculum.
