package com.projetosParadigmas.Services;

import com.projetosParadigmas.Repositorys.TutorRepository;
import com.projetosParadigmas.model.Tutor;
import com.projetosParadigmas.model.dtos.TutorDTO;
import com.projetosParadigmas.model.mapper.TutorMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TutorService {

    private final TutorRepository tutorRepository;

    private final TutorMapper tutorMapper;

    public ResponseEntity<Tutor> addTutor(TutorDTO dto){

        Tutor tutor = tutorMapper.map(dto);

        return ResponseEntity.ok(tutorRepository.save(tutor));

    }

}
