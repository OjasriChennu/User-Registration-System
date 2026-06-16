CREATE DATABASE registrationdb;

USE registrationdb;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(100),
    mobile VARCHAR(10),
    password VARCHAR(50)
);