# Composed Calc

ComposedCalc is a modern, lightweight Android calculator application built with Jetpack Compose and Material Design 3. It offers a clean interactive UI for mathematical expression evaluation.

---

## Features

- **Jetpack Compose UI**: Modern, fully declarative user interface built with Material 3 components (`Scaffold`, `FilledTonalButton`).
- **Expression Evaluation**: Powered by [`exp4j`](https://www.objecthunter.net/exp4j/) to accurately evaluate arithmetic operations.
- **Auto-Scrolling Display**: Large numbers and long expressions seamlessly scroll horizontally as text is entered.
- **Edge-to-Edge Design**: Full edge-to-edge layout integration respecting system status bars and navigation cutouts.
- **Keyboard Controls**:
  - Digits `0` through `9`
  - Operations: Addition (`+`), Subtraction (`-`), Multiplication (`×`), Division (`÷`), Percentage (`%`), Decimal (`.`)
  - Clear (`C`) to backspace individual characters
  - All Clear (`AC`) to reset state
  - Equals (`=`) to evaluate expressions

---

## Tech Stack & Dependencies

- **Language**: Kotlin 2.2+
- **UI Framework**: Jetpack Compose with Material 3
- **Expression Engine**: `exp4j` (`net.objecthunter:exp4j:0.4.8`)
- **Min SDK**: API Level 24 (Android 7.0)
- **Target SDK**: API Level 37
- **Build System**: Gradle with Kotlin DSL (`build.gradle.kts`) and Version Catalog (`libs.versions.toml`)

---

## Project Structure

```text
ComposedCalc/
├── app/
│   ├── src/main/java/dev/eledrissi/composedcalc/
│   │   ├── MainActivity.kt          # Main Activity & Calculator UI composables
│   │   └── ui/theme/
│   │       ├── Color.kt             # Material 3 Color Palette
│   │       ├── Theme.kt             # ComposedCalc Application Theme
│   │       └── Type.kt              # Typography styles
│   ├── build.gradle.kts             # Module-level Gradle configuration
│   └── AndroidManifest.xml          # App Manifest
├── gradle/
│   └── libs.versions.toml           # Dependency Version Catalog
└── build.gradle.kts                 # Root Gradle configuration
```

---

## Getting Started

### Prerequisites

- Android Studio (Ladybug / Meerkat or newer)
- JDK 11 or higher
- Android SDK API 37

### Building and Running

1. **Clone the repository:**
   ```bash
   git clone https://github.com/eledrissi/ComposedCalc.git
   cd ComposedCalc
   ```

2. **Build the Debug APK:**
   ```bash
   ./gradlew assembleDebug
   ```

3. **Install on device or emulator:**
   ```bash
   ./gradlew installDebug
   ```

---

## License

Distributed under the MIT License.
