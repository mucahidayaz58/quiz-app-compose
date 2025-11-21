plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.google.services) // Firebase Google Services eklentisi
}

android {
    namespace = "com.greyinc.quizapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.greyinc.quizapp"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    // AnyThink (Core + Ad Networks)
    implementation("com.anythink.sdk:core-tpn:6.4.69")
    implementation("com.anythink.sdk:nativead-tpn:6.4.69")
    implementation("com.anythink.sdk:banner-tpn:6.4.69")
    implementation("com.anythink.sdk:interstitial-tpn:6.4.69")
    implementation("com.anythink.sdk:rewardedvideo-tpn:6.4.69")
    implementation("com.anythink.sdk:splash-tpn:6.4.69")

    // Reklam Ağları
    implementation("com.anythink.sdk:adapter-tpn-vungle:6.4.56")
    implementation("com.vungle:vungle-ads:7.4.3")
    implementation("com.anythink.sdk:adapter-tpn-unityads:6.4.56.1")
    implementation("com.unity3d.ads:unity-ads:4.13.1")
    implementation("com.anythink.sdk:adapter-tpn-ironsource:6.4.56.1")
    implementation("com.anythink.sdk:adapter-tpn-pangle-nonchina:6.4.56")
    implementation("com.anythink.sdk:adapter-tpn-inmobi:6.4.56")
    implementation("com.inmobi.monetization:inmobi-ads-kotlin:10.8.0")
    implementation("com.anythink.sdk:adapter-tpn-applovin:6.4.56.1")
    implementation("com.applovin:applovin-sdk:13.1.0")
    implementation("com.mbridge.msdk.oversea:mbridge_android_sdk:16.9.11")
    implementation("com.anythink.sdk:adapter-tpn-chartboost:6.4.56")
    implementation("com.anythink.sdk:adapter-tpn-fyber:6.4.56")
    implementation("com.fyber:marketplace-sdk:8.3.5")
    // Room
    implementation("androidx.room:room-ktx:2.5.2")
    implementation("androidx.room:room-runtime:2.5.2")
    kapt("androidx.room:room-compiler:2.5.2")

    // Firebase Firestore
    implementation("com.google.firebase:firebase-firestore-ktx:24.6.1")

    // GSON
    implementation("com.google.code.gson:gson:2.10.1")

    // Lottie
    implementation("com.airbnb.android:lottie-compose:6.1.0")

    // Navigation
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Compose UI
    implementation("androidx.compose.material:material-icons-extended:1.5.0")
    implementation("androidx.compose.material3:material3:1.0.0")

    // AndroidX
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.navigation.runtime.android)

    // Test
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
