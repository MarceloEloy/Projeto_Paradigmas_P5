package com.projetosParadigmas.controllers;

import com.projetosParadigmas.Services.ServicoService;
import com.projetosParadigmas.model.dtos.ServicoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/servicos")
@RequiredArgsConstructor
public class ServicoController {


    private final ServicoService service;

    @PostMapping(path = "/post")
    public ResponseEntity addServico(@RequestBody ServicoDTO dto){

        return service.addServico(dto);

    }

}
