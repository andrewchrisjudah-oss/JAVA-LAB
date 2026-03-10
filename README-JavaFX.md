# JavaFX Setup and Run Instructions (Windows)

This project contains a JavaFX `StudentUI` in package `ui`. To run the JavaFX UI on another Windows PC using simple `javac`/`java`, follow these steps.

Prerequisites:
- JDK 11 or newer installed and `java`/`javac` on PATH.
- Download a matching JavaFX SDK (OpenJFX) from https://openjfx.io and unzip it (e.g., `C:\javafx-sdk-21.0.2`).

Quick commands (adjust path to your JavaFX SDK):

Compile:
```
javac --module-path "C:\javafx-sdk-21.0.2\lib" --add-modules javafx.controls -d . *.java
```

Run:
```
java --module-path "C:\javafx-sdk-21.0.2\lib" --add-modules javafx.controls -cp . ui.StudentUI
```

Helper scripts:
- `compile_javafx.bat` - compiles using `%JAVAFX_LIB%` (or defaults to `./javafx-sdk-21.0.2/lib` if present).
- `run_javafx.bat` - runs the JavaFX UI using `%JAVAFX_LIB%`.

VS Code tips:
- Add the JavaFX SDK as a library in your Java project settings or set an environment variable `JAVAFX_LIB` pointing to the SDK `lib` folder.
- For debugging via `launch.json`, add the VM args:
```
--module-path "C:/javafx-sdk-21.0.2/lib" --add-modules javafx.controls
```

Notes:
- Make sure the JavaFX SDK version matches your JDK major version (e.g., JavaFX 20/21 with JDK 17+).
- If you prefer Maven/Gradle, consider using the JavaFX plugins/dependencies instead of manual module-path commands.