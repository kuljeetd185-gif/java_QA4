-- Create Database
CREATE DATABASE IF NOT EXISTS expense_tracker;

USE expense_tracker;

-- Users Table (For Login - Optional)
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL
);

-- Categories Table
CREATE TABLE categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

-- Expenses Table
CREATE TABLE expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    exp_date DATE NOT NULL,
    category VARCHAR(50) NOT NULL,
    amount DOUBLE NOT NULL,
    description VARCHAR(200)
);

-- Insert Sample User
INSERT INTO users (username, password)
VALUES ('admin', '1234');

-- Insert Sample Categories
INSERT INTO categories (name)
VALUES ('Food'), ('Travel'), ('Shopping'), ('Bills');

-- Insert Sample Expense
INSERT INTO expenses (exp_date, category, amount, description)
VALUES
(CURDATE(), 'Food', 250, 'Lunch');
