package com.lucasmartins.mineiracaodados.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.lucasmartins.mineiracaodados.model.Turma;
import com.lucasmartins.mineiracaodados.repository.TurmaRepository;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

  @Autowired
  private TurmaRepository turmaRepository;

  // CREATE - cadastrar nova turma
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Turma criarTurma(@RequestBody Turma turma) {
    return turmaRepository.save(turma);
  }


  // READ - buscar uma turma por ID
  @GetMapping("/{id}")
  public Turma buscarTurmaPorId(@PathVariable Long id) {
      Optional<Turma> turma = turmaRepository.findById(id);
      return turma.orElse(null);
  }

  // READ - listar todas as turmas
  @GetMapping
  public List<Turma> listarTurmas() {
      return turmaRepository.findAll();
  }

  // UPDATE - atualizar uma turma pelo ID
  @PutMapping("/{id}")
  public Turma atualizarTurma(@PathVariable Long id, @RequestBody Turma turmaAtualizada) {
      return turmaRepository.findById(id).map(turma -> {
          turma.setNome(turmaAtualizada.getNome());
          turma.setQuantidadeAlunos(turmaAtualizada.getQuantidadeAlunos());
          return turmaRepository.save(turma);
      }).orElse(null);
  }

  // DELETE - excluir uma turma pelo ID
  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deletarTurma(@PathVariable Long id) {
      turmaRepository.deleteById(id);
  }
}