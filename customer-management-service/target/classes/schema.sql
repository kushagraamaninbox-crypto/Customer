-- ============================================
-- Customer Management Microservice - Database Schema
-- Compatible with PostgreSQL (Neon)
-- ============================================

-- Drop tables if they exist
DROP TABLE IF EXISTS order_history CASCADE;
DROP TABLE IF EXISTS customer_addresses CASCADE;
DROP TABLE IF EXISTS customers CASCADE;
DROP TABLE IF EXISTS order_types CASCADE;
DROP TABLE IF EXISTS customer_types CASCADE;

-- ============================================
-- Lookup Tables
-- ============================================

CREATE TABLE customer_types (
                                id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                code VARCHAR(20) NOT NULL UNIQUE,
                                description VARCHAR(100) NOT NULL,
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE order_types (
                             id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             code VARCHAR(30) NOT NULL UNIQUE,
                             description VARCHAR(100) NOT NULL,
                             created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ============================================
-- Core Tables
-- ============================================

CREATE TABLE customers (
                           id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           customer_code VARCHAR(50) NOT NULL UNIQUE,
                           first_name VARCHAR(100) NOT NULL,
                           last_name VARCHAR(100) NOT NULL,
                           email VARCHAR(255) NOT NULL UNIQUE,
                           date_of_birth DATE,
                           joined_date DATE NOT NULL,
                           preferred_language VARCHAR(20) DEFAULT 'English',
                           special_assistance BOOLEAN DEFAULT FALSE,
                           test_customer BOOLEAN DEFAULT FALSE,
                           customer_type_id INT NOT NULL,
                           loyalty_level VARCHAR(20) DEFAULT 'Standard',
                           marketing_opt_in BOOLEAN DEFAULT FALSE,
                           day_phone VARCHAR(20),
                           evening_phone VARCHAR(20),
                           mobile_phone VARCHAR(20),
                           prospect BOOLEAN DEFAULT FALSE,
                           recommendation_engine_url VARCHAR(500),
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           CONSTRAINT fk_customer_type
                               FOREIGN KEY (customer_type_id)
                                   REFERENCES customer_types(id)
);

CREATE TABLE customer_addresses (
                                    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                    customer_id BIGINT NOT NULL,
                                    address_type VARCHAR(20) NOT NULL,
                                    street_address VARCHAR(255) NOT NULL,
                                    city VARCHAR(100) NOT NULL,
                                    state VARCHAR(50) NOT NULL,
                                    zip_code VARCHAR(20) NOT NULL,
                                    country VARCHAR(50) DEFAULT 'US',
                                    is_default BOOLEAN DEFAULT FALSE,
                                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                    CONSTRAINT fk_address_customer
                                        FOREIGN KEY (customer_id)
                                            REFERENCES customers(id)
                                            ON DELETE CASCADE
);

CREATE TABLE order_history (
                               id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                               customer_id BIGINT NOT NULL,
                               order_number VARCHAR(50) NOT NULL,
                               order_type_id INT NOT NULL,
                               order_date TIMESTAMP NOT NULL,
                               representative VARCHAR(100),
                               note TEXT,
                               record_type VARCHAR(30) DEFAULT 'INTERNAL',
                               is_external BOOLEAN DEFAULT FALSE,
                               work_queue_created BOOLEAN DEFAULT FALSE,
                               work_queue_type_id INT,
                               work_queue_reason VARCHAR(255),
                               work_queue_due_date DATE,
                               work_queue_notes TEXT,
                               created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                               updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                               CONSTRAINT fk_order_customer
                                   FOREIGN KEY (customer_id)
                                       REFERENCES customers(id)
                                       ON DELETE CASCADE,
                               CONSTRAINT fk_order_type
                                   FOREIGN KEY (order_type_id)
                                       REFERENCES order_types(id)
);

-- ============================================
-- Indexes for Performance
-- ============================================

CREATE INDEX idx_customer_email
    ON customers(email);

CREATE INDEX idx_customer_code
    ON customers(customer_code);

CREATE INDEX idx_customer_type
    ON customers(customer_type_id);

CREATE INDEX idx_customer_name
    ON customers(last_name, first_name);

CREATE INDEX idx_address_customer
    ON customer_addresses(customer_id);

CREATE INDEX idx_address_type
    ON customer_addresses(address_type);

CREATE INDEX idx_order_customer
    ON order_history(customer_id);

CREATE INDEX idx_order_number
    ON order_history(order_number);

CREATE INDEX idx_order_date
    ON order_history(order_date);

CREATE INDEX idx_order_type
    ON order_history(order_type_id);

-- ============================================
-- Column Comments
-- ============================================

COMMENT ON COLUMN customer_addresses.address_type IS
'PRIMARY, SHIPPING, BILLING';