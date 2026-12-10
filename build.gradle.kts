buildscript {
    dependencies {
        // Pin a Kotlin Gradle Plugin version supported by AGP 9.3.1.
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.20")
    }
}

plugins {
    id("com.android.application") version "9.3.1" apply false
}
