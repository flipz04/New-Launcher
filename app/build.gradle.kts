
plugins {
    id("com.android.application")
}

android {
    namespace = "com.aurihome.launcher"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.aurihome.launcher"
        minSdk = 26
        targetSdk = 28
        versionCode = 1
        versionName = "0.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
