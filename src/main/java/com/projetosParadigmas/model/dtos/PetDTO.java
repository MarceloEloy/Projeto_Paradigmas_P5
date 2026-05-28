package com.projetosParadigmas.model.dtos;

import com.projetosParadigmas.model.enums.Tamanho;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PetDTO(
        Integer id,
        @NotBlank String nome,
        @NotBlank String especie,
        String raca,
        Integer idade,
        @NotNull Tamanho tamanho,
        String observacoes,
        Integer idPetTutor
) {}