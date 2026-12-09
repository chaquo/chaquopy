pluginManagement {
    repositories {
        maven { url = uri("../maven") }
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        // mavenCentral enforces rate limits against GitHub Actions, so use a mirror.
        maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2") }
        gradlePluginPortal()
    }
    plugins {
        id("com.chaquo.python") version file("../VERSION.txt").readText().trim()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2") }
    }
}
include(":app")
include(":compileOnly")
