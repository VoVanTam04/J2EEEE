@echo off
echo Starting Course Registration System...
set JAVA_HOME=C:\Program Files\Java\jdk-23
set PATH=%JAVA_HOME%\bin;%PATH%

REM Check if maven wrapper exists, if not download it
if not exist ".mvn\wrapper\maven-wrapper.jar" (
    echo Downloading Maven Wrapper...
    if not exist ".mvn\wrapper" mkdir ".mvn\wrapper"
    powershell -Command "Invoke-WebRequest -Uri https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar -OutFile .mvn\wrapper\maven-wrapper.jar"
)

echo Building and starting the application...
call mvnw.cmd clean spring-boot:run

pause
