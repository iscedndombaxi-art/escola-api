package com.escola.api.service;

import com.escola.api.exception.ResourceNotFoundException;
import com.escola.api.model.Disciplina;
import com.escola.api.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository) {
        this.disciplinaRepository = disciplinaRepository;
    }

    public List<Disciplina> listarTodas() {
        return disciplinaRepository.findAll();
    }

    public Disciplina buscarPorId(Long id) {
        return disciplinaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Disciplina não encontrada com o ID: " + id));
    }

    public Disciplina criar(Disciplina disciplina) {
        return disciplinaRepository.save(disciplina);
    }

    public Disciplina atualizar(Long id, Disciplina dadosAtualizados) {
        Disciplina existente = buscarPorId(id);
        existente.setNome(dadosAtualizados.getNome());
        existente.setCargaHoraria(dadosAtualizados.getCargaHoraria());
        existente.setProfessor(dadosAtualizados.getProfessor());
        return disciplinaRepository.save(existente);
    }

    public void eliminar(Long id) {
        Disciplina existente = buscarPorId(id);
        disciplinaRepository.delete(existente);
    }
}
