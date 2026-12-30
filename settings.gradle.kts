// `pluginManagement.repositories` is separate from dependency repositories and is
// NOT inherited from `dependencyResolutionManagement`. Without this block Gradle
// only searches the plugin portal, and the Android plugin fails to resolve.
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        // Google-hosted Maven Central mirror avoids transient 429 responses
        // from repo.maven.apache.org in GitHub-hosted CI runners.
        maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2") }
        // Google-hosted Maven Central mirror avoids transient 429 responses
        // from repo.maven.apache.org in GitHub-hosted CI runners.
        maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2") }
        // Google-hosted Maven Central mirror avoids transient 429 responses
        // from repo.maven.apache.org in GitHub-hosted CI runners.
        maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2") }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TVSRideCompanion"
include(":app")