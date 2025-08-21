-- Criação das tabelas
CREATE TABLE IF NOT EXISTS imoveis (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    endereco TEXT NOT NULL,
    tipo TEXT NOT NULL,
    area REAL NOT NULL,
    valor_aluguel REAL NOT NULL,
    disponivel BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS clientes (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    cpf TEXT NOT NULL UNIQUE,
    telefone TEXT
);

CREATE TABLE IF NOT EXISTS contratos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_imovel INTEGER NOT NULL,
    id_cliente INTEGER NOT NULL,
    valor REAL NOT NULL,
    data_inicio TEXT NOT NULL,
    data_fim TEXT NOT NULL,
    FOREIGN KEY (id_imovel) REFERENCES imoveis(id),
    FOREIGN KEY (id_cliente) REFERENCES clientes(id)
);

-- Inserção de dados iniciais
INSERT INTO imoveis (endereco, tipo, area, valor_aluguel, disponivel) VALUES
('Rua A, 123', 'Casa', 120.5, 1500.00, true),
('Av. B, 456', 'Apartamento', 80.0, 1200.00, true),
('Rua C, 789', 'Casa', 200.0, 2500.00, false);

INSERT INTO clientes (nome, cpf, telefone) VALUES
('João Silva', '123.456.789-00', '(11) 99999-1111'),
('Maria Santos', '987.654.321-00', '(11) 99999-2222'),
('Pedro Almeida', '456.789.123-00', '(11) 99999-3333');

INSERT INTO contratos (id_imovel, id_cliente, valor, data_inicio, data_fim) VALUES
(1, 1, 1500.00, '2025-01-01', '2025-12-31'),
(2, 2, 1200.00, '2025-06-01', '2025-08-30'),
(3, 3, 2500.00, '2025-07-01', '2025-09-15');