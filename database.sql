CREATE DATABASE IF NOT EXISTS vehicledb
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

USE vehicledb;

CREATE TABLE IF NOT EXISTS vehicle (
                                       id           BIGINT NOT NULL AUTO_INCREMENT,
                                       vin          VARCHAR(17) NOT NULL,
    `year`       INT NOT NULL,
    make         VARCHAR(255),
    model        VARCHAR(255),
    color        VARCHAR(255),
    vehicle_type ENUM('CAR', 'MOTORCYCLE', 'SUV', 'TRUCK', 'VAN'),
    odometer     INT NOT NULL,
    price        DECIMAL(10, 2),
    PRIMARY KEY (id)
    ) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS dealership (
                                          id      BIGINT NOT NULL AUTO_INCREMENT,
                                          name    VARCHAR(255),
    address VARCHAR(255),
    phone   VARCHAR(255),
    PRIMARY KEY (id)
    ) ENGINE = InnoDB;