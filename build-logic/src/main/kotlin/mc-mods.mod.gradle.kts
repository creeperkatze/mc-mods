import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.tasks.bundling.AbstractArchiveTask
import org.gradle.language.jvm.tasks.ProcessResources

plugins {
	`java-library`
}

val modId = modProperty("mod_id")
val javaVersion = mcVersion("java").toInt()
val releaseVersion = "${modProperty("mod_version")}+$minecraftVersion"
val fabricLoaderMinimum = extensions.getByType<VersionCatalogsExtension>().named("libs").version("fabric-loader-minimum")

// Tells apart version projects of different mods, which share names like 26.4-fabric
group = "${modProperty("maven_group")}.$modId"
version = "$releaseVersion-$loader"
base.archivesName = modDirectory.asFile.name

java {
	toolchain.languageVersion = JavaLanguageVersion.of(javaVersion)
	withSourcesJar()
}

repositories {
	mavenCentral()
	maven("https://maven.terraformersmc.com/releases/")
	maven("https://maven.isxander.dev/releases/")
	maven("https://maven.quiltmc.org/repository/release/")
	exclusiveContent {
		forRepository { maven("https://api.modrinth.com/maven") }
		filter { includeGroup("maven.modrinth") }
	}
}

// For the root runAll task the first mod of this target puts every other mod of it on its runtime classpath
val allTargetProjects = targetProjects(name)
if (providers.gradleProperty("runAll").orNull == name && allTargetProjects.first() == project) {
	dependencies {
		(allTargetProjects - project).forEach { other ->
			// Remapped Fabric builds expose their dev jar through Loom's namedElements
			"runtimeOnly"(if (isObfuscated && loader == "fabric") project(other.path, "namedElements") else project(other.path))
		}
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.encoding = "UTF-8"
	options.release = javaVersion
}

tasks.withType<AbstractArchiveTask>().configureEach {
	isPreserveFileTimestamps = false
	isReproducibleFileOrder = true
}

tasks.withType<Jar>().configureEach {
	val licenseName = "LICENSE_$modId"
	from(modDirectory.file("LICENSE")) {
		rename { licenseName }
	}
}

tasks.named<ProcessResources>("processResources") {
	val properties = mapOf(
		"version" to releaseVersion,
		"mod_id" to modId,
		"mod_folder" to modDirectory.asFile.name,
		"mod_name" to modProperty("mod_name"),
		"mod_description" to modProperty("mod_description"),
		"mod_license" to modProperty("mod_license"),
		"minecraft_version" to minecraftVersion,
		// Fabric reads ~1.21.1 as below 1.22, which would include every later 1.21 release
		"minecraft_dependency" to if (isObfuscated) minecraftVersion else "~$minecraftVersion",
		"java_version" to javaVersion.toString(),
		// A fixed floor instead of the loader built against, so packs on older loaders still work
		"fabric_loader_minimum" to fabricLoaderMinimum,
		// Any NeoForge build for this Minecraft version, not only the one built against
		// Betas sort below their release, so a beta stays the floor until a release exists
		"neoforge_dependency" to mcVersion("neoforge").let { if ('-' in it) it else it.substringBeforeLast('.') },
		"yacl_version" to mcVersion("yacl-$loader").removeSuffix("-$loader")
	)
	inputs.properties(properties)
	filesMatching(listOf("fabric.mod.json", "META-INF/neoforge.mods.toml", "*.mixins.json")) {
		expand(properties)
	}
}
