@echo off
chcp 65001 >nul
echo Compiling PTMOC project...

REM Set Java environment variables
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-25.0.0.36-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%

REM Compile core modules
echo Compiling core modules...
javac -cp src -d bin src/com/ptmoc/core/BaseModule.java src/com/ptmoc/core/CryptoModule.java src/com/ptmoc/core/EvalModule.java src/com/ptmoc/core/package-info.java
if %errorlevel% neq 0 (
    echo Core modules compilation failed!
    pause
    exit /b 1
)

REM Compile model modules
echo Compiling model modules...
javac -cp src -d bin src/com/ptmoc/model/Entity.java src/com/ptmoc/model/KeyPair.java src/com/ptmoc/model/Polynomial.java src/com/ptmoc/model/PublicParameters.java src/com/ptmoc/model/package-info.java
if %errorlevel% neq 0 (
    echo Model modules compilation failed!
    pause
    exit /b 1
)

REM Compile utility modules
echo Compiling utility modules...
javac -cp src -d bin src/com/ptmoc/util/CryptoUtil.java src/com/ptmoc/util/MathUtil.java src/com/ptmoc/util/package-info.java
if %errorlevel% neq 0 (
    echo Utility modules compilation failed!
    pause
    exit /b 1
)

REM Compile test modules
echo Compiling test modules...
javac -cp src -d bin src/com/ptmoc/test/SimpleTest.java src/com/ptmoc/test/package-info.java
if %errorlevel% neq 0 (
    echo Test modules compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Running simple test...
java -cp bin com.ptmoc.test.SimpleTest

echo.
echo Compilation and testing completed!
pause
