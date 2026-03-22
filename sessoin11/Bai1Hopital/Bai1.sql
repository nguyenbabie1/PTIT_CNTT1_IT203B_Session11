DROP TABLE IF EXISTS patients;

CREATE TABLE patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    disease VARCHAR(255)
);

INSERT INTO patients(name, disease) 
VALUES 
('Bách','Em đoán xem'),
('Bình','boy lạnh lùng'),
('Cường','Tốt Tốt');