package com.projetosParadigmas.model.mapper;

import com.projetosParadigmas.model.Servico;
import com.projetosParadigmas.model.dtos.ServicoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServicoMapper {

    @Mapping(target = "descricao", source = "descricao")
    Servico map(ServicoDTO dto);

}
