package com.escola.api.service;

import com.escola.api.exception.ResourceNotFoundException;
import com.escola.api.model.Classificacao;
import com.escola.api.repository.ClassificacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassificacaoService {

    private final ClassificacaoRepository classificacaoRepository;

    public ClassificacaoService(ClassificacaoRepository classificacaoRepository) {
        this.classificacaoRepository = classificacaoRepository;
    }

    public List<Classificacao> listarTodas() {
        return classificacaoRepository.findAll();
    }

    public List<Classificacao> listarPorEstudanteId(Long estudanteId) {
        return classificacaoRepository.findByEstudanteId(estudanteId);
    }

    public Classificacao buscarPorId(Long id) {
        return classificacaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Classificação não encontrada com o ID: " + id));
    }

    public Classificacao criar(Classificacao classificacao) {
        return classificacaoRepository.save(classificacao);
    }

    public Classificacao atualizar(Long id, Classificacao dadosAtualizados) {
        Classificacao existente = buscarPorId(id);
        existente.setNota(dadosAtualizados.getNota());
        existente.setObservacao(dadosAtualizados.getObservacao());
        existente.setEstudante(dadosAtualizados.getEstudante());
        existente.setDisciplina(dadosAtualizados.getDisciplina());
        return classificacaoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Classificacao existente = buscarPorId(id);
        classificacaoRepository.delete(existente);
    }
}
