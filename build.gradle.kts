// Root build.gradle.kts

plugins {
    // Versions must be defined here for Gradle to load them
    id("com.android.application") version "8.7.1" apply false
    id("org.jetbrains.kotlin.android") version "1.9.24" apply false
}

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        // Add Android Gradle plugin manually (required for BasePlugin)
        classpath("com.android.tools.build:gradle:8.7.1")

        // Fix for Java 11+ missing JAXB + Guava class issues
        classpath("com.google.guava:guava:31.1-jre")
        classpath("javax.xml.bind:jaxb-api:2.3.1")
        classpath("org.glassfish.jaxb:jaxb-runtime:2.3.1")
        classpath("javax.activation:activation:1.1.1")
    }
}

