package com.projetosParadigmas.model.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record TutorDTO(
        Integer id,
        @NotBlank String nome,
        @NotBlank String telefone,
        @Email @NotBlank String email,
        String endereco,
        List<PetDTO> pets
) {}