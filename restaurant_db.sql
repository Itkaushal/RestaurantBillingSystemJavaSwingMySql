CREATE DATABASE restaurant_db;

USE restaurant_db;

CREATE TABLE users(
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE,
    password VARCHAR(100),
    role VARCHAR(20)
);

INSERT INTO users(username,password,role)
VALUES('admin','1234','ADMIN');

CREATE TABLE food_items(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    category VARCHAR(50),
    price DOUBLE
);

INSERT INTO food_items(name,category,price) VALUES
('Burger','Fast Food',120),
('Pizza','Fast Food',250),
('Pasta','Italian',180),
('Cold Drink','Beverage',50);

CREATE TABLE bills(
    id INT PRIMARY KEY AUTO_INCREMENT,
    bill_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    subtotal DOUBLE,
    gst DOUBLE,
    total DOUBLE
);

CREATE TABLE bill_items(
    id INT PRIMARY KEY AUTO_INCREMENT,
    bill_id INT,
    food_id INT,
    quantity INT,
    amount DOUBLE,
    FOREIGN KEY (bill_id) REFERENCES bills(id),
    FOREIGN KEY (food_id) REFERENCES food_items(id)
);