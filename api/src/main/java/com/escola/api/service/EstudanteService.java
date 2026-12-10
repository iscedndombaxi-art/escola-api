package com.escola.api.service;

import com.escola.api.exception.ResourceNotFoundException;
import com.escola.api.model.Estudante;
import com.escola.api.repository.EstudanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudanteService {

    private final EstudanteRepository estudanteRepository;

    public EstudanteService(EstudanteRepository estudanteRepository) {
        this.estudanteRepository = estudanteRepository;
    }

    public List<Estudante> listarTodos() {
        return estudanteRepository.findAll();
    }

    public Estudante buscarPorId(Long id) {
        return estudanteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudante não encontrado com o ID: " + id));
    }

    public Estudante criar(Estudante estudante) {
        return estudanteRepository.save(estudante);
    }

    public Estudante atualizar(Long id, Estudante dadosAtualizados) {
        Estudante existente = buscarPorId(id);
        existente.setNome(dadosAtualizados.getNome());
        existente.setEmail(dadosAtualizados.getEmail());
        existente.setMatricula(dadosAtualizados.getMatricula());
        return estudanteRepository.save(existente);
    }

    public void eliminar(Long id) {
        Estudante existente = buscarPorId(id);
        estudanteRepository.delete(existente);
    }
}
