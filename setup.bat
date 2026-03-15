@echo off
echo ==========================================
echo Medical Appointment Booking System Setup
echo ==========================================
echo.

echo [1/2] Setting up database...
mysql -u root -p < database-setup.sql
if errorlevel 1 (
    echo ERROR: Database setup failed. Check MySQL is running.
    pause
    exit /b 1
)
echo Database created successfully!
echo.

echo [2/2] Building project...
call mvn clean install -DskipTests
if errorlevel 1 (
    echo ERROR: Build failed.
    pause
    exit /b 1
)
echo.
echo ==========================================
echo Setup Complete!
echo ==========================================
echo To start the application, run: run.bat
echo.
pause
