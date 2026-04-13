CREATE DATABASE IF NOT EXISTS outpass_db;
USE outpass_db;

CREATE TABLE IF NOT EXISTS users (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role     ENUM('STUDENT', 'WARDEN') NOT NULL
);

CREATE TABLE IF NOT EXISTS outpass_requests (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    student_id  INT NOT NULL,
    reason      TEXT NOT NULL,
    out_date    DATE NOT NULL,
    return_date DATE NOT NULL,
    status      ENUM('PENDING', 'APPROVED', 'REJECTED') DEFAULT 'PENDING',
    FOREIGN KEY (student_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Insert dummy data for manual testing
-- NOTE: In a real environment, passwords should be hashed!
INSERT IGNORE INTO users (username, password, role) VALUES ('student1', 'pass@01', 'STUDENT');
INSERT IGNORE INTO users (username, password, role) VALUES ('student2', 'pass@02', 'STUDENT');
INSERT IGNORE INTO users (username, password, role) VALUES ('student3', 'pass@03', 'STUDENT');
INSERT IGNORE INTO users (username, password, role) VALUES ('warden', 'admin@123', 'WARDEN');
