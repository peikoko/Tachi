pluginManagement {
    repositories {
        maven { setUrl("https://maven.aliyun.com/repository/gradle-plugin") }
        maven { setUrl("https://maven.aliyun.com/repository/google") }
        maven { setUrl("https://maven.aliyun.com/repository/central") }
        gradlePluginPortal()
        mavenCentral()
        google()
    }
}

rootProject.name = "TachiyomiJ2K"
include(":app")
