plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.appu.smarttunealarmx"
    compileSdk = 34
    buildToolsVersion = "33.0.2" // ✅ Fix for Termux AAPT2

    defaultConfig {
        applicationId = "com.appu.smarttunealarmx"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")

    // Fix for Java 11+ JAXB missing
    implementation("javax.xml.bind:jaxb-api:2.3.1")
    implementation("org.glassfish.jaxb:jaxb-runtime:2.3.1")
}

