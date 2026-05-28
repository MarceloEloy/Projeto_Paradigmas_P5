package com.projetosParadigmas.controllers;

import com.projetosParadigmas.Services.PetService;
import com.projetosParadigmas.model.Pet;
import com.projetosParadigmas.model.dtos.PetDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(path = "/pets")
@RequiredArgsConstructor
@RestController
public class PetController {

    private final PetService petService;

    @PostMapping(path = "post")
    public ResponseEntity<Pet> addPet(@RequestBody PetDTO dto){

        return petService.addPet(dto);

    }
}
