plugins {
    id("java")
}

subprojects {
    apply(plugin = "java")
    group = "fr.jessee.dbprovider"
    group = "fr.jessee.dBProvider"
    version = "1.0.0"

    repositories {
        mavenCentral()
        maven("https://repo.papermc.io/repository/maven-public/")
    }

    java {
        toolchain.languageVersion = JavaLanguageVersion.of(25)
    }

    tasks {
        withType().configureEach {
            if (this is JavaCompile) {
                options.encoding = "UTF-8"
            }
        }
    }
}


