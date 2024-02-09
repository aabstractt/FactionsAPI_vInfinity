import it.bitrule.plorex.script.ASpotlessPlugin
import it.bitrule.plorex.script.CommonPlugin
import it.bitrule.plorex.script.PublishPlugin

plugins {
    id("java")
    id("maven-publish")
    id("idea")
    alias(libs.plugins.shadow)
}

//Automatically download dependencies source code
idea {
    module {
        isDownloadSources = true
        isDownloadJavadoc = false
    }
}

subprojects {
    version = rootProject.version

    apply<ASpotlessPlugin>()
    apply<PublishPlugin>()
    apply<CommonPlugin>()
    apply(plugin = "java")

    repositories {
        mavenLocal()
        maven("https://repo.unnamed.team/repository/unnamed-public/")
    }

    dependencies {
        implementation(rootProject.libs.annotations.get())
        implementation(rootProject.libs.lombok.get())
        compileOnly(rootProject.libs.mot.get())

        compileOnly(rootProject.libs.cyrusShared.get())
        compileOnly(rootProject.libs.plorexshared.get())

        annotationProcessor(rootProject.libs.lombok.get())
    }

    java {
        withSourcesJar()
    }

    tasks.compileJava {
        options.encoding = "UTF-8"
        options.compilerArgs.add("-Xpkginfo:always")
    }

    tasks.withType<AbstractCopyTask>() {
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }

    tasks {
        named("build") {
            dependsOn(named("spotlessApply"))
        }
    }
}