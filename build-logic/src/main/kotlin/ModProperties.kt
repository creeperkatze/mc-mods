import org.gradle.api.Project
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.file.Directory
import org.gradle.api.provider.Provider
import java.util.Properties

// Mod properties live in the mod folder, the parent of every Minecraft and loader version project
val Project.modDirectory: Directory
	get() = requireNotNull(parent).layout.projectDirectory

fun Project.readModProperties(directory: Directory = modDirectory): Map<String, String> {
	val contents = providers.fileContents(directory.file("mod.properties")).asText.get()
	val properties = Properties().apply { contents.reader().use(::load) }
	return properties.stringPropertyNames().associateWith(properties::getProperty)
}

fun Project.modProperty(key: String): String =
	requireNotNull(optionalModProperty(key).takeIf(String::isNotBlank)) {
		"Missing $key in ${requireNotNull(parent).name}/mod.properties"
	}

fun Project.optionalModProperty(key: String): String = readModProperties()[key].orEmpty()

fun Project.modPropertyList(key: String): List<String> =
	optionalModProperty(key).split(',').map(String::trim).filter(String::isNotEmpty)

// Version projects are named <minecraft>-<loader>
val Project.minecraftVersion: String
	get() = name.substringBeforeLast('-')

// Every Minecraft version the jar built for this target also runs on, oldest first
val Project.supportedMinecraftVersions: List<String>
	get() = if (minecraftVersion == "26.4") listOf("26.4", "26.4.1") else listOf(minecraftVersion)

val Project.loader: String
	get() = name.substringAfterLast('-')

// The projects of every mod that supports a <minecraft>-<loader> target
fun Project.targetProjects(target: String): List<Project> =
	rootProject.childProjects.values.mapNotNull { it.childProjects[target] }.sortedBy { it.path }

// Minecraft was obfuscated before 26.1, so Fabric needs Loom's remapping plugin there
val Project.isObfuscated: Boolean
	get() = minecraftVersion.startsWith("1.")

// Remapped Fabric builds take mod dependencies through Loom's mod* configurations
fun Project.modConfiguration(name: String): String =
	if (isObfuscated && loader == "fabric") "mod${name.replaceFirstChar(Char::uppercaseChar)}" else name

val Project.minecraftCatalog: VersionCatalog
	get() = extensions.getByType(VersionCatalogsExtension::class.java)
		.named("mc${minecraftVersion.replace('.', 'x')}")

fun VersionCatalog.version(alias: String): String = findVersion(alias).get().requiredVersion

fun Project.mcVersion(alias: String): String = minecraftCatalog.version(alias)

fun Project.mcLibrary(alias: String): Provider<MinimalExternalModuleDependency> =
	minecraftCatalog.findLibrary(alias).orElseThrow {
		IllegalArgumentException("Missing dependency '$alias' for Minecraft $minecraftVersion")
	}
