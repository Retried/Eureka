pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/") {
            name = "Fabric"
        }
        maven("https://maven.minecraftforge.net") {
            name = "Forge"
        }
        maven("https://maven.architectury.dev/") {
            name = "Architectury"
        }
    }

    resolutionStrategy {
        eachPlugin {
            // If we request Forge, actually give it the correct artifact.
            if (requested.id.id == "net.minecraftforge.gradle") {
                useModule("${requested.id}:ForgeGradle:${requested.version}")
            }

            if (requested.id.namespace?.startsWith("org.jetbrains.kotlin") == true) {
                val kotlin_version: String by settings
                useVersion(kotlin_version)
            }
        }
    }
}

// common/ has no project of its own on this branch: forge/ compiles its sources directly, see forge/build.gradle
include("forge")

rootProject.name = "vs-eureka-mod"
