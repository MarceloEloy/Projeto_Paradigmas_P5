package com.projetosParadigmas.Services;

import com.projetosParadigmas.Repositorys.PetRepository;
import com.projetosParadigmas.Repositorys.TutorRepository;
import com.projetosParadigmas.model.Pet;
import com.projetosParadigmas.model.Tutor;
import com.projetosParadigmas.model.dtos.PetDTO;
import com.projetosParadigmas.model.mapper.PetMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PetService {

    private final PetRepository petRepository;

    private final TutorRepository tutorRepository;

    private final PetMapper mapper;

    public ResponseEntity<Pet> addPet(PetDTO dto){

        Pet pet = mapper.map(dto);
        pet.setPetTutor(tutorRepository.findById(dto.idPetTutor()).get());

        return ResponseEntity.ok( petRepository.save(pet));
    }
}
