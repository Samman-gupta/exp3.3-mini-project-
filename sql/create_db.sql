CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

CREATE TABLE IF NOT EXISTS student (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(150),
  course VARCHAR(150),
  fees DOUBLE
);

CREATE TABLE IF NOT EXISTS fee_transaction (
  id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT,
  type VARCHAR(20),
  amount DOUBLE,
  timestamp DATETIME,
  FOREIGN KEY (student_id) REFERENCES student(id)
);
