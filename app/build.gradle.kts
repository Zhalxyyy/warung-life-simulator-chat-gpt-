plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.zhalxyyy.warungautobot"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.zhalxyyy.warungautobot"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}
