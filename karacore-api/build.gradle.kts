plugins {
    java
    `maven-publish`
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
}

tasks.jar {
    manifest {
        attributes(
            "Implementation-Title" to "KaraCore-API",
            "Implementation-Version" to project.version,
            "Implementation-Vendor" to "Hyble",
            "Specification-Title" to "KaraCore-API",
            "Specification-Version" to project.version,
            "Specification-Vendor" to "Hyble"
        )
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])

            pom {
                name.set("KaraCore API")
                description.set("API for KaraCore - High-Performance Minecraft Server")
                url.set("https://github.com/hybleltd/karacore")

                licenses {
                    license {
                        name.set("Custom License")
                        url.set("https://github.com/hybleltd/karacore/blob/main/LICENSE")
                    }
                }

                developers {
                    developer {
                        id.set("hyble")
                        name.set("Hyble")
                        email.set("dev@hyble.net")
                    }
                }

                scm {
                    connection.set("scm:git:git://github.com/hybleltd/karacore.git")
                    developerConnection.set("scm:git:ssh://github.com/hybleltd/karacore.git")
                    url.set("https://github.com/hybleltd/karacore")
                }
            }
        }
    }
}
