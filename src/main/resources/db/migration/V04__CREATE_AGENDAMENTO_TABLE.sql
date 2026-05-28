CREATE TABLE Agendamento (
    id_agendamento INT PRIMARY KEY AUTO_INCREMENT,

    id_pet INT NOT NULL,
    id_servico INT NOT NULL,

    data_hora DATETIME NOT NULL,

    status_agendamento ENUM(
        'AGENDADO',
        'CONCLUIDO',
        'CANCELADO'
    ) DEFAULT 'AGENDADO',

    observacoes VARCHAR(255),

    FOREIGN KEY (id_pet)
        REFERENCES Pet(id_pet)
        ON DELETE CASCADE,

    FOREIGN KEY (id_servico)
        REFERENCES Servico(id_servico)
);
