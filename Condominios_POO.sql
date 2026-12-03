CREATE DATABASE IF NOT EXISTS Condominios;
USE Condominios;

CREATE TABLE Edificio(
    cod_edificio INT PRIMARY KEY AUTO_INCREMENT,
    endereco VARCHAR(255) NOT NULL,
    data_construcao DATE NOT NULL,
    data_vistoria DATE NOT NULL,
    FULLTEXT KEY ft_edificio_endereco (endereco)
) ENGINE=InnoDB;

CREATE TABLE Apartamento(
    num_apartamento INT,
    cod_edificio INT,
    PRIMARY KEY(num_apartamento, cod_edificio),
    FOREIGN KEY (cod_edificio) REFERENCES Edificio(cod_edificio),
    area DECIMAL(8, 2) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE Pessoa(
    cpf VARCHAR(14) PRIMARY KEY,
    num_apartamento INT,
    cod_edificio INT,
    FOREIGN KEY(num_apartamento, cod_edificio)
        REFERENCES Apartamento(num_apartamento, cod_edificio),
    nome VARCHAR(255) NOT NULL,
    sexo CHAR(1) NOT NULL CHECK(sexo IN ('M', 'F')),
    data_nascimento DATE NOT NULL,
    FULLTEXT KEY ft_pessoa_nome (nome)
) ENGINE=InnoDB;
