package com.escola.api.controller;

import com.escola.api.model.Classificacao;
import com.escola.api.service.ClassificacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classificacoes")
public class ClassificacaoController {

    private final ClassificacaoService classificacaoService;

    public ClassificacaoController(ClassificacaoService classificacaoService) {
        this.classificacaoService = classificacaoService;
    }

    @GetMapping
    public ResponseEntity<List<Classificacao>> listarTodas() {
        return ResponseEntity.ok(classificacaoService.listarTodas());
    }

    @GetMapping("/estudante/{estudanteId}")
    public ResponseEntity<List<Classificacao>> listarPorEstudante(@PathVariable Long estudanteId) {
        return ResponseEntity.ok(classificacaoService.listarPorEstudanteId(estudanteId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Classificacao> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(classificacaoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Classificacao> criar(@Valid @RequestBody Classificacao classificacao) {
        Classificacao criada = classificacaoService.criar(classificacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Classificacao> atualizar(@PathVariable Long id, @Valid @RequestBody Classificacao classificacao) {
        return ResponseEntity.ok(classificacaoService.atualizar(id, classificacao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        classificacaoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
