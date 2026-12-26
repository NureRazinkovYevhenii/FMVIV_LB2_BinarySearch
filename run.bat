@echo off
setlocal
cd /d "%~dp0"
chcp 65001 >nul
if not exist build mkdir build
set "KEY=key-2.12.3-exe.jar"
if not exist "%KEY%" set "KEY=..\tools\key-2.12.3-exe.jar"
if /I "%~1"=="replay" goto key
if /I "%~1"=="prove" goto key
if /I "%~1"=="gui" goto key
javac -encoding UTF-8 -d build src\BinarySearch.java app\Main.java tests\BinarySearchTest.java
if errorlevel 1 goto error
if /I "%~1"=="test" (
    java -cp build BinarySearchTest
    exit /b
)
if /I "%~1"=="demo" (
    java "-Dstdout.encoding=UTF-8" -cp build Main demo
    exit /b
)
java "-Dstdout.encoding=UTF-8" -cp build Main
if errorlevel 1 goto error
exit /b 0

:key
if not exist "%KEY%" (
    echo KeY 2.12.3 required. See README.md
    exit /b 1
)
if /I "%~1"=="gui" (
    java "-Duser.home=%CD%\build" -jar "%KEY%" proofs\BinarySearch.proof
    exit /b
)
javac -proc:none -cp "%KEY%" -d build tests\Verify.java
if errorlevel 1 goto error
java -Xmx2g "-Duser.home=%CD%\build" -Djava.awt.headless=true -cp "%KEY%;build" Verify %1
exit /b

:error
echo Java error. Check that both javac and java are in PATH.
if "%~1"=="" pause
exit /b 1
