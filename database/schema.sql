-- Military Weapons Management System Database Schema

CREATE DATABASE IF NOT EXISTS military_weapons_db;
USE military_weapons_db;

-- Weapons Table
CREATE TABLE IF NOT EXISTS weapons (
    weapon_id INT PRIMARY KEY AUTO_INCREMENT,
    weapon_name VARCHAR(100) NOT NULL,
    weapon_type VARCHAR(50) NOT NULL,
    serial_number VARCHAR(50) UNIQUE NOT NULL,
    manufacturer VARCHAR(100),
    caliber VARCHAR(20),
    quantity INT NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'Available',
    location VARCHAR(100),
    date_acquired DATE,
    last_maintenance_date DATE,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Sample data for testing
INSERT INTO weapons (weapon_name, weapon_type, serial_number, manufacturer, caliber, quantity, status, location, date_acquired) VALUES
('M4A1 Carbine', 'Assault Rifle', 'M4-001-2024', 'Colt Defense', '5.56mm', 50, 'Available', 'Armory A', '2024-01-15'),
('M16A4', 'Assault Rifle', 'M16-002-2024', 'FN Herstal', '5.56mm', 30, 'Available', 'Armory A', '2024-02-01'),
('M249 SAW', 'Light Machine Gun', 'M249-001-2024', 'FN Herstal', '5.56mm', 10, 'In Use', 'Field Unit 1', '2024-01-20'),
('M9 Pistol', 'Pistol', 'M9-001-2024', 'Beretta', '9mm', 100, 'Available', 'Armory B', '2024-01-10'),
('M24 Sniper Rifle', 'Sniper Rifle', 'M24-001-2024', 'Remington', '7.62mm', 5, 'Maintenance', 'Armory A', '2023-12-15');
