
-- db.sql - Create database and tables for Thoga Kade
DROP DATABASE IF EXISTS thogakade;
CREATE DATABASE thogakade;
USE thogakade;

-- Customers table
CREATE TABLE customers (
  customer_id VARCHAR(10) PRIMARY KEY,
  title VARCHAR(5),
  name VARCHAR(50),
  dob DATE,
  salary DOUBLE,
  address VARCHAR(100),
  city VARCHAR(50),
  province VARCHAR(50),
  postal_code VARCHAR(10)
);

INSERT INTO customers VALUES
('C001', 'Mr.', 'Danapala', '1981-02-06', 40000, 'No.20 Walana', 'Panadura', 'Western', '12500');

-- Items table
CREATE TABLE items (
  item_code VARCHAR(10) PRIMARY KEY,
  description VARCHAR(100),
  pack_size VARCHAR(20),
  unit_price DOUBLE,
  qty_on_hand INT
);

INSERT INTO items VALUES
('P001', 'Keerisamba Retail', '1kg', 105.00, 3000);
