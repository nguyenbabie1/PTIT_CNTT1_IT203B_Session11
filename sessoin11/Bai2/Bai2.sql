CREATE DATABASE IF NOT EXISTS Medixin_db;
USE Medixin_db;

DROP TABLE IF EXISTS Pharmacy;

CREATE TABLE Pharmacy (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          medicine_name VARCHAR(100),
                          stock INT
);

INSERT INTO Pharmacy(medicine_name, stock) VALUES
                                               ('Paracetamol', 100),
                                               ('Amoxicillin', 50),
                                               ('Vitamin C', 200);