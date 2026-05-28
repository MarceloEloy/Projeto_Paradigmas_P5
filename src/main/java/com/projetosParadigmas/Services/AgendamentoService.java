package com.projetosParadigmas.Services;

import com.projetosParadigmas.Repositorys.AgendamentoRepository;
import com.projetosParadigmas.Repositorys.PetRepository;
import com.projetosParadigmas.Repositorys.ServicoRepository;
import com.projetosParadigmas.Repositorys.TutorRepository;
import com.projetosParadigmas.model.Agendamento;
import com.projetosParadigmas.model.dtos.AgendamentoDTO;
import com.projetosParadigmas.model.mapper.AgendamentoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoMapper agendamentoMapper;

    private final AgendamentoRepository agendamentoRepository;

    private final PetRepository petRepository;

    private final ServicoRepository servicoRepository;

    public ResponseEntity<Agendamento> addAgendamento(AgendamentoDTO dto){

        Agendamento agendamento = agendamentoMapper.map(dto);

        agendamento.setAgendamentoPet(petRepository.findById(dto.idAgendamentoPet()).get());
        agendamento.setAgendamentoServico(servicoRepository.findById(dto.idAgendamentoServico()).get());

        return ResponseEntity.ok(agendamentoRepository.save(agendamento));

    }

}
