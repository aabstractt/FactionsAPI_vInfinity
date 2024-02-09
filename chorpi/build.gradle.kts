plugins {
    alias(libs.plugins.shadow)
}

dependencies {
    implementation(project(":api"))


    compileOnly(libs.chorpi.get())
    compileOnly(libs.miwiklark.get())
}

tasks {
    assemble {
        dependsOn(shadowJar)
    }
}