package com.projetosParadigmas.model.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record ServicoDTO(
        Integer id,
        @NotBlank String descricao,
        @NotNull BigDecimal valor
) {}