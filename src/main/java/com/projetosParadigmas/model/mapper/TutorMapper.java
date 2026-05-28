package com.projetosParadigmas.model.mapper;

import com.projetosParadigmas.model.Tutor;
import com.projetosParadigmas.model.dtos.TutorDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TutorMapper {

    @Mapping(source = "nome", target = "nome")
    Tutor map(TutorDTO tutorDTO);

}
