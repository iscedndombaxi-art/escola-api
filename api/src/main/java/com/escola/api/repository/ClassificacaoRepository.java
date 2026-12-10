package com.escola.api.repository;

import com.escola.api.model.Classificacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClassificacaoRepository extends JpaRepository<Classificacao, Long> {
    List<Classificacao> findByEstudanteId(Long estudanteId);
}
