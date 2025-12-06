-- Create database
CREATE DATABASE IF NOT EXISTS testdb;
USE testdb;

-- Create products table
CREATE TABLE IF NOT EXISTS products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    price DECIMAL(10,2)
);

-- Insert sample data
INSERT INTO products (name, price) VALUES
('Blue Top', 500.00),
('Men T-Shirt', 400.00),
('Sleeveless Dress', 600.00);

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100),
    password VARCHAR(100)
);

-- Insert test users
INSERT INTO users (email, password) VALUES
('test@example.com', 'Test123'),
('demo@test.com', 'Demo123');