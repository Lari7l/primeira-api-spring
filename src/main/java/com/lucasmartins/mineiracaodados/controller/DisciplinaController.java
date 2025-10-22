package com.lucasmartins.mineiracaodados.controller;

import org.springframework.web.bind.annotation.*;
import com.lucasmartins.mineiracaodados.model.Disciplina;
import com.lucasmartins.mineiracaodados.repository.DisciplinaRepository;
import java.util.List;

@RestController
@RequestMapping("/disciplinas")
public class DisciplinaController {

    private final DisciplinaRepository repository;

    public DisciplinaController(DisciplinaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Disciplina> listarDisciplinas() {
        return repository.findAll();
    }

    @PostMapping
    public Disciplina criarDisciplina(@RequestBody Disciplina disciplina) {
        return repository.save(disciplina);
    }
}
