subprojects {
    apply(plugin = "java-library")
    apply(plugin = "maven-publish")

    group = "io.pkts"
    version = "3.0.11-SNAPSHOT"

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
