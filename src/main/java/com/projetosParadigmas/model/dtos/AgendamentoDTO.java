package com.projetosParadigmas.model.dtos;

import com.projetosParadigmas.model.enums.AgendamentoE;
import jakarta.validation.constraints.NotNull;

public record AgendamentoDTO(
        Integer id,
        @NotNull AgendamentoE agendamento,
        String observacoes,
        @NotNull Integer idAgendamentoPet,
        @NotNull Integer idAgendamentoServico
) {}