package com.projetosParadigmas.Repositorys;

import com.projetosParadigmas.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Integer> {
}
