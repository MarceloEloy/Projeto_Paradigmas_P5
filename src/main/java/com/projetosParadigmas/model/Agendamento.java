package com.projetosParadigmas.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.projetosParadigmas.model.enums.AgendamentoE;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "agendamento")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_agendamento")
    private Integer id;

    @Column(name = "data_hora")
    private LocalDateTime data_hora;

    @Column(name = "status_agendamento")
    @Enumerated(EnumType.STRING)
    private AgendamentoE agendamento;

    @Column(name = "observacoes")
    private String observacoes;

    @JoinColumn(name = "id_pet")
    @ManyToOne
    @JsonBackReference
    private Pet agendamentoPet;

    @JoinColumn(name = "id_servico")
    @ManyToOne
    @JsonBackReference
    private Servico agendamentoServico;

}
