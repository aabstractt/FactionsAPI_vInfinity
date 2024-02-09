plugins {
    alias(libs.plugins.shadow)
}

tasks {
    assemble {
        dependsOn(shadowJar)
    }
}