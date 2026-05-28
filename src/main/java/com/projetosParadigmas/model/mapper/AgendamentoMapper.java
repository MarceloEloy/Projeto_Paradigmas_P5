package com.projetosParadigmas.model.mapper;

import com.projetosParadigmas.model.Agendamento;
import com.projetosParadigmas.model.dtos.AgendamentoDTO;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface AgendamentoMapper {

    @Mapping(target = "observacoes", source = "observacoes")
    Agendamento map(AgendamentoDTO dto);

    @AfterMapping
    default void aftermap(@MappingTarget Agendamento agendamento){
        agendamento.setData_hora(LocalDateTime.now());
    }
}
