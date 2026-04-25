@echo off

echo compile start

if "%1"=="raw" (
    echo running raw mode...

    java Main
    goto end
)

javac --module-path "C:\javafx\javafx-sdk-26\lib" --add-modules javafx.controls Main.java

if errorlevel 1 (
    echo.
    echo ❌ compilation failed
    exit /b %errorlevel%
)

echo.
echo ✅ compiled successfully
echo start run
echo ------------

java --module-path "C:\javafx\javafx-sdk-26\lib" --add-modules javafx.controls Main

:end
echo ---------
echo finish