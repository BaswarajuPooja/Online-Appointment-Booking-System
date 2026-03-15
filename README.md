# Medical Appointment Booking System

A Spring Boot web application for booking medical appointments online.

## Features
- ✅ User Registration & Login
- ✅ View Available Doctors
- ✅ Book Appointments
- ✅ View My Appointments
- ✅ Cancel Appointments

---

## Quick Start

### Prerequisites
- ✅ Java 17+ (You have Java 23 - Great!)
- ❌ Maven 3.6+ (Need to install)
- MySQL 8.0+

### Install Maven First
**Download:** https://maven.apache.org/download.cgi
- Download `apache-maven-3.9.5-bin.zip`
- Extract to `C:\Maven\apache-maven-3.9.5`
- Add to PATH: `C:\Maven\apache-maven-3.9.5\bin`
- Restart PowerShell and run: `mvn -version`

### Setup (3 Steps)

**1. Setup Database**
```bash
mysql -u root -p < database-setup.sql
```
*(Press Enter if no password)*

**2. Configure Password** *(if needed)*  
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.password=YOUR_PASSWORD
```

**3. Run Application**
```bash
.\run.bat
```

The application will:
- Start automatically
- Open your browser when ready
- Show the webpage at http://localhost:8080

### Test Credentials
- **Patient**: `john@example.com` / `password123`
- **Doctor**: `sarah.johnson@hospital.com` / `password123`

---

## Troubleshooting

**MySQL Connection Error:**
- Start MySQL: `net start MySQL80`
- Verify password in `application.properties`

**Port 8080 in use:**
- Change in `application.properties`: `server.port=8081`

**Maven not found:**
- Install: `choco install maven`
- Download: https://maven.apache.org/download.cgi

---

## Tech Stack
- Spring Boot 3.1.5
- Spring Security
- Thymeleaf
- MySQL
- Maven

## Project Structure
```
src/main/
├── java/com/example/appointmentbooking/
│   ├── controller/          # Web controllers
│   ├── service/             # Business logic
│   ├── repository/          # Database access
│   ├── model/               # Entity classes (User, Doctor, Appointment)
│   └── config/              # Security & configuration
└── resources/
    ├── templates/           # HTML pages (Thymeleaf)
    ├── static/css/          # Stylesheets
    └── application.properties
```
