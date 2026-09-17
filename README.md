# CLI-Student-Manager

Menu captures, searches, deletes and reports in-memory student records with minimum-age and basic email validation.

This is a full application. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Menu captures, searches, deletes and reports in-memory student records with minimum-age and basic email validation.

## Stack and structure

Java SE; Java SE. Build system: Maven. Verified with JDK 21.0.1. Original configured Java level: 20.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Maven 3.8+. Run from this repository root.

Declared dependencies: junit:junit:4.13.2; org.hamcrest:hamcrest-core:1.3; External educational it.jar providing it.Gogga; version unspecified; original machine-relative reference.

The educational `it.jar` is not bundled or available in this export. Obtain it from your course/library provider with permission, place it under `lib/`, and set the matching `file.reference`/classpath property in `nbproject/project.properties`. Its version and distribution license are not established here. Build is blocked until it is supplied.

```text
mvn test package
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "target/classes;lib/*" com.mycompany.testfora16112.TestforA16112
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `com.mycompany.testfora16112.TestforA16112`

Existing automated tests: `mvn test`. The repaired student-manager suite contains 15 passing JUnit 4 tests.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

Bundled text records are synthetic examples replacing original records; they are not real people or production data. Some exercises write to these files, so use a disposable local copy for runs.

## Verification

Build passed. 15 tests passed; none failed or were skipped. Interactive application flow was not exercised. 

Repairs:

- Preserve escaped input newline during email sanitization
- Repair existing JUnit fixture constructor, missing stream imports and output capture/restore; preserve test cases.

## Known limitations


## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
