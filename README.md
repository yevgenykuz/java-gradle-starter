# Java Gradle Starter

Java, Gradle based playground starter project.

[![CI](https://github.com/yevgenykuz/java-gradle-starter/actions/workflows/ci.yml/badge.svg)](https://github.com/yevgenykuz/java-gradle-starter/actions/workflows/ci.yml)
[![Test coverage](https://codecov.io/gh/yevgenykuz/java-gradle-starter/branch/main/graph/badge.svg)](https://codecov.io/gh/yevgenykuz/java-gradle-starter)

## Features

This starter includes:

* **Logback** - Console and rotating file logging - see [logback.xml](src/main/resources/logback.xml)
* **JUnit 6 + Hamcrest** - Testing frameworks
* **Executable jar creation** - See the Shadow plugin section in [build.gradle](build.gradle)
* **GitHub Actions CI with Codecov** - Builds and checks on JDK 17, 21 and 25 on Linux, macOS and Windows, and
  reports coverage to Codecov - see [ci.yml](.github/workflows/ci.yml)
* **Basic Gradle profiles with parameter injection** - See [temp.properties](src/main/resources/temp.properties)
  and [build.gradle](build.gradle)
* **Code quality tools** - Checkstyle, PMD and SpotBugs (with FindSecBugs) - see [build.gradle](build.gradle) and
  [tools](tools)
* **Dependabot** - Monthly grouped updates for Gradle dependencies and GitHub Actions - see
  [dependabot.yml](.github/dependabot.yml)
* **GitHub templates** - Issue and pull request templates, see the [.github](.github) folder and the `.md` files in
  the root folder

## Requirements

* JDK 17 or newer. The Gradle wrapper downloads the right Gradle version on first use.

## Usage

### Start a new project from this template

1. Click **Use this template** on GitHub (or clone the repository).
2. Rename the starter to your project:
   * `rootProject.name` in [settings.gradle](settings.gradle)
   * `group`, `version` and `description` in [build.gradle](build.gradle)
   * The `com.yevgenyk` package in `src/main/java` and `src/test/java`, the `Main-Class` attribute in
     [build.gradle](build.gradle) and the `com.yevgenyk` logger in [logback.xml](src/main/resources/logback.xml)
   * The `pom` details (URLs, license, developers) in the `publishing` section of [build.gradle](build.gradle)
   * The `@author` and `@since` tags in the Java files
3. Update the badges and links in this README, and [CODEOWNERS](.github/CODEOWNERS) and the assignees in
   [dependabot.yml](.github/dependabot.yml).
4. For coverage reports, add the repository to [Codecov](https://codecov.io) and set its token as the
   `CODECOV_TOKEN` repository secret, or remove the Codecov step from [ci.yml](.github/workflows/ci.yml).

### Build and run

```shell
./gradlew check        # compile, test, coverage report, Checkstyle, PMD and SpotBugs
./gradlew shadowJar    # executable jar with all dependencies, in build/libs
java -jar build/libs/java-gradle-starter-1.0.0-SNAPSHOT.jar
```

### Profiles

The `development` profile is the default. Pick a profile with `-Pprofile`:

```shell
./gradlew -Pprofile=production shadowJar
```

Each profile file (`profile-<name>.gradle`) sets values that replace `@token@` placeholders in
[temp.properties](src/main/resources/temp.properties) when resources are processed.

### Publishing

The `maven-publish` and `signing` plugins are set up with the POM details, but no repository. To publish, add a
repository to the `publishing` section and configure
[signing](https://docs.gradle.org/current/userguide/signing_plugin.html), or remove both plugins if you don't need
them. `./gradlew publishToMavenLocal` works without either.

## Meta

### Authors

[yevgenykuz](https://github.com/yevgenykuz)

### License

[MIT License](LICENSE)
