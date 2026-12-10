package com.escola.api.controller;

import com.escola.api.model.Estudante;
import com.escola.api.service.EstudanteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

    private final EstudanteService estudanteService;

    public EstudanteController(EstudanteService estudanteService) {
        this.estudanteService = estudanteService;
    }

    @GetMapping
    public ResponseEntity<List<Estudante>> listarTodos() {
        return ResponseEntity.ok(estudanteService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudante> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(estudanteService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Estudante> criar(@Valid @RequestBody Estudante estudante) {
        Estudante criado = estudanteService.criar(estudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudante> atualizar(@PathVariable Long id, @Valid @RequestBody Estudante estudante) {
        return ResponseEntity.ok(estudanteService.atualizar(id, estudante));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        estudanteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
