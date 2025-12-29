plugins {
    java
    `maven-publish`
}

dependencies {
    implementation(project(":karacore-api"))
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")

    // YAML Configuration
    implementation("org.yaml:snakeyaml:2.2")
    implementation("me.carleslc.Simple-YAML:Simple-Yaml:1.8.4")

    // Profiler
    implementation("com.github.technove:Flare:34637f3f87")
}

tasks.jar {
    manifest {
        attributes(
            "Main-Class" to "org.bukkit.craftbukkit.Main",
            "Implementation-Title" to "KaraCore",
            "Implementation-Version" to project.version,
            "Implementation-Vendor" to "Hyble",
            "Specification-Title" to "KaraCore",
            "Specification-Version" to project.version,
            "Specification-Vendor" to "Hyble",
            "Brand-Id" to "hyble:karacore",
            "Brand-Name" to "KaraCore",
            "Multi-Release" to "true"
        )
    }
}

tasks.processResources {
    val props = mapOf(
        "version" to project.version,
        "mcVersion" to "1.21.11",
        "developer" to "Hyble"
    )

    inputs.properties(props)

    filesMatching("karacore.yml") {
        expand(props)
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])

            pom {
                name.set("KaraCore Server")
                description.set("KaraCore - High-Performance Minecraft Server")
                url.set("https://github.com/hybleltd/karacore")

                developers {
                    developer {
                        id.set("hyble")
                        name.set("Hyble")
                        email.set("dev@hyble.net")
                    }
                }
            }
        }
    }
}
