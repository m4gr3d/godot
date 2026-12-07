// This is the root directory of the Godot Android gradle build.
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven { url = uri("https://plugins.gradle.org/m2/") }
        maven { url = uri("https://central.sonatype.com/repository/maven-snapshots/") }
    }
}

include(":assetPackInstallTime")
include(":dataLib")
include(":fusedDepsLib")
