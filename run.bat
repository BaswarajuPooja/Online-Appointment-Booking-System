@echo off
echo Starting in 10 seconds...

REM Add Maven to PATH
set PATH=%PATH%;C:\apache-maven-3.9.11\bin

REM Check if JAR exists, if not build it
if not exist "target\appointment-booking-1.0.0.jar" (
    echo Building project...
    call mvn clean package -DskipTests -q
)

REM Start application with optimized settings
start /B java -jar -Dspring.jmx.enabled=false -XX:TieredStopAtLevel=1 target\appointment-booking-1.0.0.jar

REM Open browser after 10 seconds
timeout /t 10 /nobreak >nul
start http://localhost:8080

echo Application at: http://localhost:8080
pause >nul
taskkill /F /IM java.exe >nul 2>&1