# Publishing to GitHub Packages

This document explains how to publish the TAF Sample library to GitHub Packages.

## Prerequisites

1. A GitHub Personal Access Token (PAT) with `write:packages` and `read:packages` scopes
2. Set up your local Gradle configuration

## Local Configuration

Create or update `~/.gradle/gradle.properties` (or `~/.gradle/gradle.properties` on Windows at `%USERPROFILE%/.gradle/gradle.properties`):

```properties
gpr.user=YOUR_GITHUB_USERNAME
gpr.token=YOUR_GITHUB_PAT_TOKEN
```

Alternatively, set environment variables:
```bash
export GITHUB_ACTOR=YOUR_GITHUB_USERNAME
export GITHUB_TOKEN=YOUR_GITHUB_PAT_TOKEN
```

## Publishing Manually

To publish the library to GitHub Packages:

```bash
./gradlew publish
```

This will:
- Build the JAR
- Generate POM metadata
- Publish to `https://maven.pkg.github.com/sid8573/taf-sample`

## Automated Publishing

The GitHub Actions workflow (`.github/workflows/publish.yml`) automatically publishes when:
1. A GitHub release is created
2. Workflow is manually triggered via Actions tab

## Consuming the Published Package

To use this library in another project, add to your `build.gradle`:

```gradle
repositories {
    maven {
        url = uri("https://maven.pkg.github.com/sid8573/taf-sample")
        credentials {
            username = System.getenv("GITHUB_ACTOR")
            password = System.getenv("GITHUB_TOKEN")
        }
    }
}

dependencies {
    testImplementation 'org.sample:taf-sample:1.0-SNAPSHOT'
}
```

## Troubleshooting

- **401 Unauthorized**: Verify your PAT token has `read:packages` scope
- **403 Forbidden**: Ensure your PAT token has `write:packages` scope for publishing
- **Cannot find artifact**: Check the GitHub Packages URL and ensure the version matches
