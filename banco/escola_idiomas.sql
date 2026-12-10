-- =====================================================
-- Sistema Escola de Idiomas 
-- =====================================================

CREATE DATABASE IF NOT EXISTS escola_idiomas
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE escola_idiomas;
SET NAMES utf8mb4;

-- Hierarquia de pessoas em UMA tabela, com a coluna tipo

CREATE TABLE pessoas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    tipo ENUM('ESTUDANTE', 'PROFESSOR') NOT NULL,
    nivel VARCHAR(20),      -- so para ESTUDANTE
    idioma VARCHAR(50)      -- so para PROFESSOR
);

-- Entidade principal
CREATE TABLE turmas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    idioma VARCHAR(50) NOT NULL,
    nivel VARCHAR(20) NOT NULL,
    horario VARCHAR(50) NOT NULL,
    capacidade INT NOT NULL,
    vagas_ocupadas INT NOT NULL DEFAULT 0,
    id_professor INT NOT NULL,
    FOREIGN KEY (id_professor) REFERENCES pessoas(id)
);

-- Operacao que liga Estudante e Turma, com data
CREATE TABLE matriculas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_estudante INT NOT NULL,
    id_turma INT NOT NULL,
    data_matricula DATE NOT NULL,
    data_encerramento DATE,
    FOREIGN KEY (id_estudante) REFERENCES pessoas(id),
    FOREIGN KEY (id_turma) REFERENCES turmas(id)
);

-- Usuario do banco criado para o projeto 
CREATE USER IF NOT EXISTS 'escola_user'@'localhost' IDENTIFIED BY 'escola123';
GRANT ALL PRIVILEGES ON escola_idiomas.* TO 'escola_user'@'localhost';
FLUSH PRIVILEGES;

-- =====================================================
-- Dados de teste
-- =====================================================
INSERT INTO pessoas (nome, cpf, tipo, nivel, idioma) VALUES
('Ana Souza',      '11111111111', 'PROFESSOR', NULL, 'Inglês'),
('Carlos Pereira', '22222222222', 'PROFESSOR', NULL, 'Espanhol'),
('Maria Silva',    '33333333333', 'ESTUDANTE', 'Básico', NULL),
('Pedro Santos',   '44444444444', 'ESTUDANTE', 'Intermediário', NULL),
('Julia Lima',     '55555555555', 'ESTUDANTE', 'Básico', NULL);

INSERT INTO turmas (idioma, nivel, horario, capacidade, vagas_ocupadas, id_professor) VALUES
('Inglês',   'Básico',        'Seg/Qua 19h', 10, 1, 1),
('Inglês',   'Intermediário', 'Ter/Qui 19h', 8,  0, 1),
('Espanhol', 'Básico',        'Sáb 9h',      2,  0, 2);

INSERT INTO matriculas (id_estudante, id_turma, data_matricula, data_encerramento) VALUES
(3, 1, '2026-11-20', NULL);

SELECT * FROM pessoas;
SELECT * FROM turmas;
SELECT * FROM matriculas;