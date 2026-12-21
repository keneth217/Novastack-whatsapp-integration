CREATE TABLE tenants (
                         id BIGINT PRIMARY KEY AUTO_INCREMENT,
                         name VARCHAR(180) NOT NULL,
                         business_email VARCHAR(180) NOT NULL,
                         phone_number VARCHAR(30),
                         business_code VARCHAR(40) NOT NULL UNIQUE,
                         status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
                         created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
                             ON UPDATE CURRENT_TIMESTAMP
);