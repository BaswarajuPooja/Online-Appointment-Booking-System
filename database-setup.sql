-- Online Appointment Booking System - Database Setup Script

-- Create Database
CREATE DATABASE IF NOT EXISTS appointment_booking_db;
USE appointment_booking_db;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20) NOT NULL UNIQUE,
    user_role VARCHAR(50) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at BIGINT NOT NULL,
    updated_at BIGINT
);

-- Doctors Table
CREATE TABLE IF NOT EXISTS doctors (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    license_number VARCHAR(100) NOT NULL UNIQUE,
    department VARCHAR(100) NOT NULL,
    experience VARCHAR(100),
    qualifications VARCHAR(255),
    is_available BOOLEAN NOT NULL DEFAULT TRUE,
    created_at BIGINT NOT NULL,
    updated_at BIGINT,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Appointments Table
CREATE TABLE IF NOT EXISTS appointments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    patient_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    appointment_date_time DATETIME NOT NULL,
    status VARCHAR(50) NOT NULL,
    reason TEXT,
    notes TEXT,
    created_at BIGINT NOT NULL,
    updated_at BIGINT,
    FOREIGN KEY (patient_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
);

-- TimeSlots Table
CREATE TABLE IF NOT EXISTS time_slots (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    doctor_id BIGINT NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    is_available BOOLEAN NOT NULL DEFAULT TRUE,
    created_at BIGINT NOT NULL,
    updated_at BIGINT,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
);

-- Create Indexes for better performance
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(user_role);
CREATE INDEX idx_doctors_specialization ON doctors(specialization);
CREATE INDEX idx_doctors_department ON doctors(department);
CREATE INDEX idx_appointments_patient ON appointments(patient_id);
CREATE INDEX idx_appointments_doctor ON appointments(doctor_id);
CREATE INDEX idx_appointments_status ON appointments(status);
CREATE INDEX idx_time_slots_doctor ON time_slots(doctor_id);

-- Insert Sample Data

-- Sample Users (Patients)
INSERT INTO users (first_name, last_name, email, password, phone_number, user_role, is_active, created_at) VALUES
('John', 'Doe', 'john@example.com', '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KnzzVgXXbVxzy.2u6m', '9876543210', 'PATIENT', TRUE, UNIX_TIMESTAMP() * 1000),
('Jane', 'Smith', 'jane@example.com', '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KnzzVgXXbVxzy.2u6m', '9876543211', 'PATIENT', TRUE, UNIX_TIMESTAMP() * 1000);

-- Sample Users (Doctors)
INSERT INTO users (first_name, last_name, email, password, phone_number, user_role, is_active, created_at) VALUES
('Dr. Sarah', 'Johnson', 'sarah.johnson@hospital.com', '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KnzzVgXXbVxzy.2u6m', '8765432101', 'DOCTOR', TRUE, UNIX_TIMESTAMP() * 1000),
('Dr. Michael', 'Brown', 'michael.brown@hospital.com', '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KnzzVgXXbVxzy.2u6m', '8765432102', 'DOCTOR', TRUE, UNIX_TIMESTAMP() * 1000),
('Dr. Emily', 'Davis', 'emily.davis@hospital.com', '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KnzzVgXXbVxzy.2u6m', '8765432103', 'DOCTOR', TRUE, UNIX_TIMESTAMP() * 1000);

-- Sample Doctors
INSERT INTO doctors (user_id, specialization, license_number, department, experience, qualifications, is_available, created_at) VALUES
(3, 'Cardiology', 'LIC001', 'Cardiology Department', '15 years', 'MD, DM Cardiology', TRUE, UNIX_TIMESTAMP() * 1000),
(4, 'Pediatrics', 'LIC002', 'Pediatrics Department', '10 years', 'MD, DCH', TRUE, UNIX_TIMESTAMP() * 1000),
(5, 'Orthopedics', 'LIC003', 'Orthopedics Department', '12 years', 'MD, DNB Orthopedics', TRUE, UNIX_TIMESTAMP() * 1000);

-- Sample TimeSlots
INSERT INTO time_slots (doctor_id, start_time, end_time, is_available, created_at) VALUES
(1, DATE_ADD(NOW(), INTERVAL 1 DAY), DATE_ADD(NOW(), INTERVAL 1 DAY) + INTERVAL 1 HOUR, TRUE, UNIX_TIMESTAMP() * 1000),
(1, DATE_ADD(NOW(), INTERVAL 2 DAY), DATE_ADD(NOW(), INTERVAL 2 DAY) + INTERVAL 1 HOUR, TRUE, UNIX_TIMESTAMP() * 1000),
(2, DATE_ADD(NOW(), INTERVAL 1 DAY), DATE_ADD(NOW(), INTERVAL 1 DAY) + INTERVAL 1 HOUR, TRUE, UNIX_TIMESTAMP() * 1000),
(3, DATE_ADD(NOW(), INTERVAL 3 DAY), DATE_ADD(NOW(), INTERVAL 3 DAY) + INTERVAL 1 HOUR, TRUE, UNIX_TIMESTAMP() * 1000);

-- Confirmation message
SELECT 'Database setup completed successfully!' as Status;
SELECT COUNT(*) as Total_Users FROM users;
SELECT COUNT(*) as Total_Doctors FROM doctors;
SELECT COUNT(*) as Total_TimeSlots FROM time_slots;
