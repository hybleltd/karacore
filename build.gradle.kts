plugins {
    java
    `maven-publish`
    id("io.papermc.paperweight.patcher") version "2.0.0-beta.14"
}

val minecraftVersion = "1.21.11"
val karaCoreVersion = "1.0.0"

allprojects {
    group = "net.hyble.karacore"
    version = "$minecraftVersion-$karaCoreVersion"

    repositories {
        mavenCentral()
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://oss.sonatype.org/content/groups/public/")
        maven("https://repo.purpurmc.org/snapshots")
    }
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "maven-publish")

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
        withSourcesJar()
        withJavadocJar()
    }

    tasks.withType<JavaCompile> {
        options.encoding = Charsets.UTF_8.name()
        options.release = 21
        options.compilerArgs.add("--add-modules=jdk.incubator.vector")
    }

    tasks.withType<Javadoc> {
        options.encoding = Charsets.UTF_8.name()
    }

    tasks.withType<ProcessResources> {
        filteringCharset = Charsets.UTF_8.name()
    }
}

paperweight {
    serverProject = project(":karacore-server")

    remapRepo = "https://repo.papermc.io/repository/maven-public/"
    decompileRepo = "https://repo.papermc.io/repository/maven-public/"

    upstreams {
        register("folia") {
            upstreamDataTask {
                projectDir = layout.projectDirectory.dir("upstream/folia")
                url = "https://github.com/PaperMC/Folia.git"
                ref = providers.gradleProperty("foliaCommit")
            }

            patchTasks {
                register("api") {
                    upstreamDir = layout.projectDirectory.dir("upstream/folia/Folia-API")
                    patchDir = layout.projectDirectory.dir("patches/api")
                    outputDir = layout.projectDirectory.dir("karacore-api")
                }
                register("server") {
                    upstreamDir = layout.projectDirectory.dir("upstream/folia/Folia-Server")
                    patchDir = layout.projectDirectory.dir("patches/server")
                    outputDir = layout.projectDirectory.dir("karacore-server")
                }
            }
        }
    }
}

tasks.register("printVersion") {
    doLast {
        println("KaraCore Version: $minecraftVersion-$karaCoreVersion")
        println("Powered by Hyble")
    }
}
