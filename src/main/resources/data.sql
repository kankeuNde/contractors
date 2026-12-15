-- schema.sql
CREATE TABLE contractor (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    city VARCHAR(100)
);

-- data.sql
INSERT INTO contractor (name, category, city) VALUES
      ('Plomberie Tremblay', 'plumbing', 'Montreal'),
      ('Laval Electric', 'electrical', 'Laval'),
      ('Rive-Sud Plumbing', 'plumbing', 'Longueuil');