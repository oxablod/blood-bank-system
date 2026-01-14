-- Criar banco de dados
CREATE DATABASE IF NOT EXISTS blood_bank;
USE blood_bank;

-- Tabela de candidatos
CREATE TABLE IF NOT EXISTS candidates (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255) NOT NULL,
    cpf VARCHAR(20) NOT NULL UNIQUE,
    rg VARCHAR(20) NOT NULL,
    data_nasc DATE NOT NULL,
    sexo VARCHAR(20) NOT NULL,
    mae VARCHAR(255) NOT NULL,
    pai VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    cep VARCHAR(10) NOT NULL,
    endereco VARCHAR(255) NOT NULL,
    numero INT NOT NULL,
    bairro VARCHAR(100) NOT NULL,
    cidade VARCHAR(100) NOT NULL,
    estado VARCHAR(2) NOT NULL,
    telefone_fixo VARCHAR(20) NOT NULL,
    celular VARCHAR(20) NOT NULL,
    altura DOUBLE NOT NULL,
    peso DOUBLE NOT NULL,
    tipo_sanguineo VARCHAR(5) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_estado (estado),
    INDEX idx_tipo_sanguineo (tipo_sanguineo),
    INDEX idx_sexo (sexo),
    INDEX idx_cpf (cpf)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Criar índices para melhor performance
CREATE INDEX idx_data_nasc ON candidates(data_nasc);
CREATE INDEX idx_peso ON candidates(peso);
CREATE INDEX idx_altura ON candidates(altura);
