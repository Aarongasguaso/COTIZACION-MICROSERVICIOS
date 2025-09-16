-- data.sql (asegurar que roles exista y luego insertar de forma idempotente)

-- Crear tabla roles si no existe (la app NO tiene entidad Role, por eso la creamos aquí)
CREATE TABLE IF NOT EXISTS roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB;

-- Insertar roles (solo si no existen)
INSERT INTO roles (name)
SELECT 'ROLE_ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'ROLE_ADMIN');

INSERT INTO roles (name)
SELECT 'ROLE_USER'
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = 'ROLE_USER');

-- Insertar usuarios por defecto (solo si no existen)
INSERT INTO users (username, password, role)
SELECT 'admin',
       '$2a$10$6Y8eN8uX2s7KP4KqL8WkUe7M/2Z6m0xGg8dFgA9iWvFzQk1uK0x2y', -- hash ejemplo (admin123)
       'ROLE_ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

INSERT INTO users (username, password, role)
SELECT 'user1',
       '$2a$10$Qw2Hj9xM4T1sVgk3J7YpUu0PqR2bL0cD8NfHgE7sXkL9vT2Z3aBxK', -- hash ejemplo (user123)
       'ROLE_USER'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'user1');
