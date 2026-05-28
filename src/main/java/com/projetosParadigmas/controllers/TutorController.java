package com.projetosParadigmas.controllers;

import com.projetosParadigmas.Services.TutorService;
import com.projetosParadigmas.model.Tutor;
import com.projetosParadigmas.model.dtos.TutorDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/tutores")
@RequiredArgsConstructor
public class TutorController {

    private final TutorService tutorService;

    @PostMapping(path = "/post")
    private ResponseEntity<Tutor> addTutor(@RequestBody TutorDTO dto){

        return tutorService.addTutor(dto);

    }

}
