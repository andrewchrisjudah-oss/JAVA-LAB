@echo off
REM Run the JavaFX UI application.
REM Set JAVAFX_LIB to the path of the JavaFX SDK lib folder (e.g., C:\javafx-sdk-21\lib)
if "%JAVAFX_LIB%"=="" (
  set "JAVAFX_LIB=%~dp0javafx-sdk-21.0.2\lib"
)
echo Using JavaFX lib: %JAVAFX_LIB%
java --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -cp . ui.StudentUI