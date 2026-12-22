import com.diffplug.spotless.LineEnding

plugins {
    id("io.pkts.java-conventions")
    id("com.diffplug.spotless") version "8.12.0"
}

dependencies {
    api(project(":pkts-buffers"))
}

description = "Core Pkts"

repositories { mavenCentral() }

spotless {
    format("misc") {
        target("*.md", ".gitignore", "**/*.csv")
        trimTrailingWhitespace()
        leadingTabsToSpaces()
        endWithNewline()
    }

    java {
        importOrder()
        removeUnusedImports()
        googleJavaFormat().aosp().reflowLongStrings()
        formatAnnotations()
    }

    kotlin { ktfmt().kotlinlangStyle() }

    kotlinGradle { ktfmt().kotlinlangStyle() }

    // Workaround: https://github.com/diffplug/spotless/issues/1644
    lineEndings = LineEnding.UNIX
}
