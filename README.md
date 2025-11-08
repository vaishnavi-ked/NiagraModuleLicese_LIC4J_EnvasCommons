# Niagara License Module Setup

# LIC4j_EnvassCommons

A small Niagara module project containing a `licenseLIC` module and related runtime artifacts. This repository includes Gradle build scripts and a Gradle wrapper so you can build and test on Windows or other platforms.

## Steps

1. Clone repository

```bash
git clone <repository-url>
cd licenseLIC-rt
```

2. Build using Gradle

```bash
gradle build
```

3. Check build output

```
licenseLIC-rt\build\libs\licenseLIC-rt.jar
```

4. Open Niagara Workbench → Tools → Certificate Management → User Trust → Import
   Import file: `envasLicense.cer`
5. Generate license file

```bash
java -cp build/libs/licenseLIC-rt.jar com.neopsis.envas.commons.license.CreateLicenseFile
```

6. Copy generated `license.lic` file to

```
C:\Users\Rentla.in\Niagara4.14\vykon\shared
```

7. Copy built module file

```
licenseLIC-rt\build\libs\licenseLIC-rt.jar
```

to Niagara modules folder

```
C:\Niagara\Niagara-4.14.0.162\modules
```

8. Restart Niagara Workbench
9. Open Palette → Verify module `licenseLIC-rt` is available

## File Locations

```
licenseLIC-rt/
├── src/com/neopsis/envas/commons/license/CreateLicenseFile.java
├── license.l4e
├── envasLicense.cer
├── build.gradle
├── settings.gradle
└── README.md
```

## Commands Summary

```bash
git clone <repository-url>
cd licenseLIC-rt
gradle build
java -cp build/libs/licenseLIC-rt.jar com.neopsis.envas.commons.license.CreateLicenseFile
```

License file path:

```
C:\Users\Rentla.in\Niagara4.14\vykon\shared
```

Module path:

```
C:\Niagara\Niagara-4.14.0.162\modules
```

