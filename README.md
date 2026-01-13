# 🥗 NutriSearch – Android Nutrition Search App

NutriSearch is an Android application that allows users to search for food items and view their nutritional information such as calories, carbohydrates, proteins, and fats.  
The app fetches real-time data from a nutrition API and displays it using a clean, modern UI following MVVM architecture.

---

## 📱 Features

- 🔍 Search food items dynamically
- 📊 Display nutrition details:
  - Calories
  - Carbohydrates
  - Proteins
  - Fats
- 🖼️ Load food images from API with placeholders & error handling
- 📋 RecyclerView-based food list
- 📄 Detailed food information screen
- ⚡ API-powered real-time data
- 🧼 Clean MVVM architecture

---

## 🛠️ Tech Stack

- **Language:** Kotlin  
- **Architecture:** MVVM (Model–View–ViewModel)  
- **UI:** XML, RecyclerView  
- **Networking:** Retrofit  
- **Async Handling:** Kotlin Coroutines  
- **Image Loading:** Glide  
- **Build System:** Gradle (KTS)  

---

## 📂 Project Structure
com.example.nutrisearch
│
├── apiServices
│ ├── ApiService.kt
│ ├── FoodApi.kt
│ └── RetrofitClient.kt
│
├── data
│ ├── FoodRepository.kt
│ └── FoodViewModel.kt
│
├── Models
│ ├── Food.kt
│ └── FoodResponse.kt
│
├── recyclerViewComponents
│ ├── FoodAdapter.kt
│ └── FoodViewHolder.kt
│
├── ui.theme
│
├── MainActivity.kt
└── FoodDetailActivity.kt

---

## 🧩 UI Resources

res
│
├── layout
│ ├── activity_main.xml
│ ├── activity_food_details.xml
│ └── item_food.xml
│
├── drawable
│ ├── ic_food_placeholder.xml
│ ├── ic_error.xml
│ ├── ic_placeholder.xml
│ └── main_bg.xml
│
├── values
│ ├── colors.xml
│ ├── strings.xml
│ └── themes.xml

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest recommended)
- Android Emulator or Physical Device
- Internet connection

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/USERNAME/NutriSearch.git
2. Open the project in Android Studio

3. Let Gradle sync complete

4. Run the app on an emulator or device

📡 API Integration

Retrofit is used for API communication

Coroutines handle background threading

API responses are mapped using Kotlin data classes

Images are loaded dynamically with proper placeholder and error handling
