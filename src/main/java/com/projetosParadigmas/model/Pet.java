package com.projetosParadigmas.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.projetosParadigmas.model.enums.Tamanho;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "pet")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pet")
    private Integer id;

    @Column(name = "nome_pet")
    private String nome;

    @Column(name = "especie")
    private String especie;

    @Column(name = "raca")
    private String raca;

    @Column(name = "idade")
    private Integer idade;

    @Column(name = "porte")
    @Enumerated(EnumType.STRING)
    private Tamanho tamanho;

    @Column(name = "observacoes")
    private String observacoes;

    @ManyToOne()
    @JoinColumn(name = "id_tutor")
    @JsonBackReference
    private Tutor petTutor;

    @OneToMany(mappedBy = "agendamentoPet", targetEntity = Agendamento.class)
    private List<Agendamento> agendamentos;
}
