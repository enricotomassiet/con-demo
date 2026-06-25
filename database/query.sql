CREATE DATABASE IF NOT EXISTS concessionario_db;
USE concessionario_db;

CREATE TABLE IF NOT EXISTS automobile (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    marca VARCHAR(100) NOT NULL,
    modello VARCHAR(100) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    anno INT NOT NULL,
    prezzo DECIMAL(10,2) NOT NULL,
    immagine VARCHAR(500)
);

DELETE FROM automobile;

INSERT INTO automobile (marca, modello, categoria, anno, prezzo, immagine) VALUES
('Fiat', 'Panda', 'Utilitarie', 2024, 16500.00,
 'https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?auto=format&fit=crop&w=900&q=80'),
('Jeep', 'Renegade', 'SUV', 2023, 29500.00,
 'https://images.unsplash.com/photo-1519641471654-76ce0107ad1b?auto=format&fit=crop&w=900&q=80'),
('Mazda', 'MX-5', 'Sportive', 2024, 36000.00,
 'https://images.unsplash.com/photo-1503736334956-4c8f8e92946d?auto=format&fit=crop&w=900&q=80'),
('Fiat', '500e', 'Elettriche', 2025, 29950.00,
 'https://images.unsplash.com/photo-1597404294360-feeeda04612e?auto=format&fit=crop&w=900&q=80');

SELECT * FROM automobile;
