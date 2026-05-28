CREATE TABLE Pet (
    id_pet INT PRIMARY KEY AUTO_INCREMENT,
    nome_pet VARCHAR(100) NOT NULL,
    especie VARCHAR(50) NOT NULL,
    raca VARCHAR(50),
    idade INT,
    porte ENUM('PEQUENO', 'MEDIO', 'GRANDE'),
    observacoes TEXT,

    id_tutor INT NOT NULL,

    FOREIGN KEY (id_tutor)
        REFERENCES Tutor(id_tutor)
        ON DELETE CASCADE
);