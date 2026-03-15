-- Update phone numbers for all doctors to be unique
USE appointment_booking_db;

-- Update phone numbers for doctors
UPDATE users SET phone_number = '9876543220' WHERE email = 'michael.chen@hospital.com';
UPDATE users SET phone_number = '9876543221' WHERE email = 'lisa.anderson@hospital.com';
UPDATE users SET phone_number = '9876543222' WHERE email = 'robert.martinez@hospital.com';
UPDATE users SET phone_number = '9876543223' WHERE email = 'jennifer.lee@hospital.com';
UPDATE users SET phone_number = '9876543224' WHERE email = 'david.park@hospital.com';
UPDATE users SET phone_number = '9876543225' WHERE email = 'amanda.wilson@hospital.com';
UPDATE users SET phone_number = '9876543226' WHERE email = 'james.thompson@hospital.com';
UPDATE users SET phone_number = '9876543227' WHERE email = 'sarah.jackson@hospital.com';

-- Update original sample doctors
UPDATE users SET phone_number = '8765432101' WHERE email = 'sarah.johnson@hospital.com';
UPDATE users SET phone_number = '8765432102' WHERE email = 'michael.brown@hospital.com';
UPDATE users SET phone_number = '8765432103' WHERE email = 'emily.davis@hospital.com';

SELECT 'Phone numbers updated successfully!' as Status;

-- Display updated doctors
SELECT u.first_name, u.last_name, u.email, u.phone_number, d.specialization 
FROM users u 
JOIN doctors d ON u.id = d.user_id 
WHERE u.user_role = 'DOCTOR'
ORDER BY u.first_name;
