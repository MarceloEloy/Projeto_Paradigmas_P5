package com.projetosParadigmas.model.mapper;

import com.projetosParadigmas.model.Pet;
import com.projetosParadigmas.model.dtos.PetDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PetMapper {

    @Mapping(source = "raca", target = "raca")
    Pet map(PetDTO dto);

}
