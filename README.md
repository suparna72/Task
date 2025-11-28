#GitHub Explorer App
        A simple and modern Android application built with Kotlin, MVVM, Retrofit, Room, Hilt, and Material Design.
The app allows users to search GitHub repositories and save their favorite ones locally.
#Features
  --Search GitHub repositories
  --Add/remove from favorites
  --Local caching with Room
  --Fast image loading using Coil
  --Modern Material UI
  --Clean MVVM architecture
  --API integration using Retrofit

#Setup Instructions
  --Clone the project
     git clone https://github.com/suparna72/Task.git
  --Open in Android Studio
     Use Android Studio Jellyfish | 2023.3.1 RC 2 or later.
  --Let Gradle sync
     All dependencies will download automatically.
  --Run the App
     Connect an Android device OR
     Run on emulator (Pixel 7 Pro, API 35 recommended)

#Dependencies Used
  --Kotlin Standard Library
  --AndroidX Core KTX
  --Lifecycle ViewModel & LiveData
  --Retrofit + Gson
  --OkHttp Logging
  --Hilt (Dependency Injection)
  --Room Database
  --RecyclerView, ConstraintLayout
  --Material Components & Compose BOM
  --Coil for image loading
  --Coroutines for async tasks

#Architecture
  --MVVM (Model-View-ViewModel)

#Notes
  --Run MainActivity to start the app
  --Bottom navigation switches between Search and Favorites
  --FAB takes user to home screen
  --Click on repository to view details and favorite toggle
  