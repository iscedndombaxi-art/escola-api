package com.escola.api.service;

import com.escola.api.exception.ResourceNotFoundException;
import com.escola.api.model.Professor;
import com.escola.api.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    public List<Professor> listarTodos() {
        return professorRepository.findAll();
    }

    public Professor buscarPorId(Long id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor não encontrado com o ID: " + id));
    }

    public Professor criar(Professor professor) {
        return professorRepository.save(professor);
    }

    public Professor atualizar(Long id, Professor dadosAtualizados) {
        Professor existente = buscarPorId(id);
        existente.setNome(dadosAtualizados.getNome());
        existente.setEmail(dadosAtualizados.getEmail());
        existente.setEspecialidade(dadosAtualizados.getEspecialidade());
        return professorRepository.save(existente);
    }

    public void eliminar(Long id) {
        Professor existente = buscarPorId(id);
        professorRepository.delete(existente);
    }
}
