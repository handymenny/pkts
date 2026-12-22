subprojects {
    apply(plugin = "java-library")
    apply(plugin = "maven-publish")

    group = "it.smartphonecombo.uecapabilityparser"
    version = "4.0.0-SNAPSHOT"

    repositories { mavenCentral() }

    configure<JavaPluginExtension> { withSourcesJar() }

    configure<PublishingExtension> {
        publications.create<MavenPublication>("maven") { from(components["java"]) }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = 17
    }

    tasks.withType<Javadoc>().configureEach { options.encoding = "UTF-8" }
}
