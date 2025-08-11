# MVI Compose List

A simple **Jetpack Compose** Android application demonstrating the **MVI (Model-View-Intent)** architecture pattern with **Kotlin Coroutines**, **State Management**, and **API Integration**.

This project fetches a list of animals from a mock API and displays them in a scrollable list using Jetpack Compose, showcasing a clean and reactive UI state flow.

---

## 🚀 Features
- **MVI Architecture** (Model-View-Intent)
- **Jetpack Compose UI**
- **Coroutines** for asynchronous operations
- **Channel & State Management**
- API integration with a repository pattern
- **ViewModel** for lifecycle-aware state handling
- **LazyColumn** for efficient list rendering
- Simple UI with images, text, and buttons

---

## 🏗 Architecture Overview
The app follows **MVI architecture**:
1. **Model**  
   Represents data and business logic (e.g., `Animal`, `AnimalRepo`, `AnimalApi`).
2. **View**  
   Jetpack Compose UI (`MainActivity.kt`) renders UI based on the current state.
3. **Intent**  
   Represents user actions (`MainIntent.kt`) such as fetching the animal list.

### Data Flow
User Action (Intent) ➡ ViewModel ➡ Repository ➡ API ➡ ViewModel ➡ UI State ➡ View

---

## 📂 Project Structure
app/
├── api/
│ ├── AnimalApi.kt # Retrofit API interface
│ ├── AnimalRepo.kt # Repository handling data fetching
│ └── AnimalService.kt # API service builder
├── model/
│ └── Animal.kt # Data model
├── view/
│ ├── MainIntent.kt # User intents
│ ├── MainState.kt # UI states
│ ├── MainViewModel.kt # ViewModel handling MVI logic
│ └── ViewModelFactory.kt # Factory for ViewModel
├── ui/theme/ # Compose theming
└── MainActivity.kt # Main UI & state observer

---

## 🛠 Tech Stack
- **Kotlin**
- **Jetpack Compose**
- **Coroutines & Flow**
- **MVI Pattern**
- **Retrofit** (assumed from API structure)
- **Material 3 Components**

---

## 📦 Setup & Installation
1. Clone the repository:
   git clone https://github.com/hchchimanshu/MVIComposeList.git
Open in Android Studio (Giraffe or newer recommended).
Make sure you have the latest Android Gradle Plugin and Kotlin.
Sync Gradle files and run the app.

▶️ Usage
Launch the app.
Tap the "Fetch Animals" button to load the list.
Scroll through the list to view images and details.

🧠 Learning Points
Implementing MVI pattern in Android with Jetpack Compose.

Managing UI state reactively with mutableStateOf.

Handling user intents with Kotlin Channels.

Connecting UI to ViewModel using Compose's reactive paradigm.
