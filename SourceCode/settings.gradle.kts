pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()

        // TopOn Core SDK
        maven { url = uri("https://jfrog.anythinktech.com/artifactory/overseas_sdk") }



        // .aar dosyaları için
        flatDir {
            dirs("libs")
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        // TopOn resmi maven
        maven { url = uri("https://artifact.anythinktech.com/repository/maven-releases/") }

        // TopOn Core SDK
        maven { url = uri("https://jfrog.anythinktech.com/artifactory/overseas_sdk") }

        // Mintegral SDK
        maven { url = uri("https://dl-maven-android.mintegral.com/repository/mbridge_android_sdk_oversea") }

        // ThinkUp SDK
        maven { url = uri("https://jfrog.thinkupsdk.com/artifactory/thinkup_sdk") }

        // .aar dosyaları için
        flatDir {
            dirs("libs")
        }
    }
}

rootProject.name = "QuizApp"
include(":app")
