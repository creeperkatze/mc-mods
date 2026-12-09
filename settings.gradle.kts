pluginManagement {
	includeBuild("build-logic")
	repositories {
		gradlePluginPortal()
		mavenCentral()
		maven("https://maven.fabricmc.net/")
		maven("https://maven.neoforged.net/releases/")
		maven("https://maven.kikugie.dev/releases/")
	}
}

plugins {
	id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
	id("dev.kikugie.stonecutter") version "0.10"
}

rootProject.name = "mc-mods"

val modTargets = mapOf(
	"accelerate" to listOf("1.21.1", "1.21.11", "26.2", "26.3", "26.4"),
	"rearrange" to listOf("1.21.1", "1.21.11", "26.2", "26.3", "26.4"),
	"organize" to listOf("1.21.1", "1.21.11", "26.2", "26.3", "26.4"),
	"gather" to listOf("26.2", "26.3", "26.4"),
	"illuminate" to listOf("1.21.1", "1.21.11", "26.2", "26.3", "26.4"),
	"resume" to listOf("1.21.1", "1.21.11", "26.2", "26.3", "26.4"),
	"exchange" to listOf("26.2", "26.3", "26.4")
)

// Voxy only exists for Fabric
val fabricOnlyMods = setOf("exchange")

dependencyResolutionManagement {
	versionCatalogs {
		modTargets.values.flatten().distinct().forEach { minecraft ->
			create("mc${minecraft.replace('.', 'x')}") {
				from(files("gradle/minecraft/$minecraft.versions.toml"))
			}
		}
	}
}

stonecutter {
	create(rootProject) {
		modTargets.forEach { (mod, targets) ->
			branch(mod) {
				targets.forEach { minecraft ->
					listOf("fabric", "neoforge").forEach { loader ->
						if (loader == "fabric" || mod !in fabricOnlyMods) {
							version("$minecraft-$loader", minecraft)
								.buildscript("build.$loader.gradle.kts")
						}
					}
				}
			}
		}
		vcsVersion = "26.4-fabric"
	}
}
