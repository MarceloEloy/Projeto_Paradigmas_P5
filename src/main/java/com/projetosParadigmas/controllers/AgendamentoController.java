package com.projetosParadigmas.controllers;

import com.projetosParadigmas.Services.AgendamentoService;
import com.projetosParadigmas.model.Agendamento;
import com.projetosParadigmas.model.dtos.AgendamentoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "agendamentos")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @PostMapping(path = "post")
    public ResponseEntity<Agendamento> addAgendamento(@RequestBody AgendamentoDTO dto){

       return agendamentoService.addAgendamento(dto);

    }

}
