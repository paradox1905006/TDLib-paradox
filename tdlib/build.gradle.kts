plugins {
    id("com.android.library")
    id("maven-publish")
}

val libVersion: String = (findProperty("VERSION_NAME") as String?) ?: "1.0.0"

android {
    namespace = "org.drinkless.tdlib"
    compileSdk = 34

    defaultConfig {
        minSdk = 21
        ndk { abiFilters += listOf("arm64-v8a", "armeabi-v7a", "x86_64", "x86") }
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release { isMinifyEnabled = false }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    // Native libs are prebuilt by the official TDLib scripts and copied into src/main/jniLibs
    sourceSets["main"].jniLibs.srcDirs("src/main/jniLibs")

    publishing {
        singleVariant("release") { withSourcesJar() }
    }
}

dependencies {
    // TdApi.java uses androidx.annotation.IntDef in its public API.
    api("androidx.annotation:annotation:1.9.1")
}

publishing {
    publications {
        register<MavenPublication>("release") {
            groupId = (findProperty("GROUP") as String?) ?: "org.drinkless"
            artifactId = "tdlib"
            version = libVersion
            afterEvaluate { from(components["release"]) }
        }
    }
}
