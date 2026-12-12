CREATE DATABASE IF NOT EXISTS estacionamento;
USE estacionamento;

CREATE TABLE IF NOT EXISTS veiculo (
    placa CHAR(7) NOT NULL PRIMARY KEY,
    modelo VARCHAR(40) NOT NULL,
    fabricante VARCHAR(40) NOT NULL,
    ano INT NOT NULL
);

-- Conferir os veículos cadastrados:
SELECT * FROM veiculo;
