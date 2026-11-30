pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    // กำหนดเวอร์ชัน plugin ไว้ที่นี่ที่เดียว -> build.gradle.kts จะมีหรือไม่มี version ก็ได้ ไม่พัง
    plugins {
        id("com.android.application") version "8.5.2"
        id("org.jetbrains.kotlin.android") version "1.9.24"
    }
}
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "SpeakerEQ"
include(":app")
