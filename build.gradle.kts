plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "id.liveai.interactive"
    compileSdk = 35
    defaultConfig {
        applicationId = "id.liveai.interactive"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}
