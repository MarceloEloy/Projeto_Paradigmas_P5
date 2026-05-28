package com.projetosParadigmas.Services;

import com.projetosParadigmas.Repositorys.ServicoRepository;
import com.projetosParadigmas.model.Servico;
import com.projetosParadigmas.model.dtos.ServicoDTO;
import com.projetosParadigmas.model.mapper.ServicoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository servicoRepository;

    private final ServicoMapper servicoMapper;

    public ResponseEntity<Servico> addServico(ServicoDTO dto){

        System.out.println(dto.descricao());

        Servico servico = servicoMapper.map(dto);

        return ResponseEntity.ok(servicoRepository.save(servico));

    };

}
