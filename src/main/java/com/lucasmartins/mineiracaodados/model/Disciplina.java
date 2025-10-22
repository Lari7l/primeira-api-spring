package com.lucasmartins.mineiracaodados.model;

import jakarta.persistence.*;

@Entity
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;
    private String horasAula;
    private String curso;
    private String professor;

    // muitas Disciplinas podem pertencer a uma Turma
    @ManyToOne
    @JoinColumn(name = "turma_id")
    private Turma turma;

    public Disciplina() {}

    public Disciplina(String descricao, String horasAula, String curso, String professor, Turma turma) {
        this.descricao = descricao;
        this.horasAula = horasAula;
        this.curso = curso;
        this.professor = professor;
        this.turma = turma;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getHorasAula() {
        return horasAula;
    }

    public void setHorasAula(String horasAula) {
        this.horasAula = horasAula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }
}
