# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**taf-sample** is a Java test automation framework (TAF) configured with Gradle, JUnit 5, Serenity BDD, REST Assured, and SQL Server support. It is published as a shared library on GitHub Packages.

## Build & Test Commands

### Build the project
```bash
./gradlew build
```

### Run all tests
```bash
./gradlew test
```

### Run a single test class
```bash
./gradlew test --tests ClassName
```

### Run a single test method
```bash
./gradlew test --tests ClassName.methodName
```

### Clean build artifacts
```bash
./gradlew clean
```

### Publish to GitHub Packages
```bash
./gradlew publish
```

See `PUBLISHING.md` for authentication setup.

## Project Structure

- **src/main/java** — TAF library source code (base classes, utilities, framework code)
- **src/main/resources** — Configuration files, test data, framework resources
- **src/test/java** — Framework tests (not consumed by library users)
- **src/test/resources** — Test fixtures and configurations
- **build.gradle** — Gradle build configuration with publishing setup
- **gradle/** — Gradle wrapper files
- **PUBLISHING.md** — GitHub Packages publishing guide

## Dependencies

### Core Framework
- **JUnit 5 (Jupiter)** — Testing framework
- **JUnit Platform** — Test execution engine

### Test Automation
- **Serenity BDD 3.9.1** — BDD framework with reporting
- **REST Assured 5.4.0** — API testing
- **SQL Server JDBC 12.4.2** — Database connectivity

## Key Architecture Notes

- Target Java 17 LTS
- Published to GitHub Packages at `https://maven.pkg.github.com/sid8573/taf-sample`
- Consumers authenticate with GitHub PAT token + `GITHUB_ACTOR` / `GITHUB_TOKEN`
- Automatic publishing on GitHub release via `.github/workflows/publish.yml`
- POM metadata includes license, developers, and SCM details for discoverability

## Best Practices

- Keep core TAF utilities in `src/main/java` (will be published)
- Framework tests go in `src/test/java` (not published)
- Maintain backward compatibility in public APIs when possible
- Document integration points for Serenity, REST Assured, and SQL Server connectors

