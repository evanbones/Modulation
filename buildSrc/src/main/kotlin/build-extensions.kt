import org.gradle.api.artifacts.dsl.RepositoryHandler
import org.gradle.kotlin.dsl.maven

val RESOURCE_OVERLAYS: Map<String, String> = linkedMapOf(
    "pre-26.1" to "<26.1",
    "26.x" to ">=26.1",
    "26.1-26.2" to ">=26.1 <26.3",
    "26.3" to ">=26.3 <26.4",
)

fun accessWidenerName(modId: String, unobfuscated: Boolean) =
    if (unobfuscated) "$modId.classtweaker" else "$modId.accesswidener"

fun RepositoryHandler.modulationRepositories() {
    mavenCentral()
    exclusiveContent {
        forRepository { maven("https://api.modrinth.com/maven") { name = "Modrinth" } }
        filter { includeGroup("maven.modrinth") }
    }
    maven("https://maven.terraformersmc.com/releases/") {
        name = "Terraformers (Mod Menu, EMI)"
        content {
            includeGroupAndSubgroups("com.terraformersmc")
            includeGroupAndSubgroups("dev.emi")
        }
    }
    maven("https://maven.isxander.dev/releases") {
        name = "Xander Maven (YACL)"
        content {
            includeGroupAndSubgroups("dev.isxander")
            includeGroupAndSubgroups("org.quiltmc.parsers")
        }
    }
    maven("https://maven.quiltmc.org/repository/release/") {
        name = "Quilt Maven"
        content { includeGroupAndSubgroups("org.quiltmc.parsers") }
    }
    maven("https://maven.caffeinemc.net/releases") {
        name = "CaffeineMC Releases (Sodium)"
        content { includeGroupAndSubgroups("net.caffeinemc") }
    }
    maven("https://maven.caffeinemc.net/snapshots") {
        name = "CaffeineMC Snapshots (Sodium)"
        content { includeGroupAndSubgroups("net.caffeinemc") }
    }
    maven("https://maven.blamejared.com") {
        name = "BlameJared (JEI)"
        content {
            includeGroupAndSubgroups("mezz.jei")
            includeGroupAndSubgroups("net.mezzdev")
        }
    }
    maven("https://maven.parchmentmc.org") {
        name = "ParchmentMC"
        content { includeGroupAndSubgroups("org.parchmentmc") }
    }
}

private val MIXIN_LISTS = listOf("mixins", "client", "server")

@Suppress("UNCHECKED_CAST")
fun pruneMixinConfig(config: java.io.File, classesDirs: Iterable<java.io.File>, sourceRoot: java.io.File, logger: org.gradle.api.logging.Logger) {
    val json = groovy.json.JsonSlurper().parse(config) as MutableMap<String, Any?>
    val packagePath = (json["package"] as String).replace('.', '/')
    for (list in MIXIN_LISTS) {
        val entries = json[list] as? List<String> ?: continue
        json[list] = entries.filter { entry ->
            val path = "$packagePath/${entry.replace('.', '/')}"
            check(java.io.File(sourceRoot, "$path.java").isFile) { "${config.name} lists $entry, which has no source file" }
            val compiled = classesDirs.any { java.io.File(it, "$path.class").isFile }
            if (!compiled) logger.info("Pruned {} from {}: not compiled for this version", entry, config.name)
            compiled
        }
    }
    config.writeText(groovy.json.JsonOutput.prettyPrint(groovy.json.JsonOutput.toJson(json)) + "\n")
}
