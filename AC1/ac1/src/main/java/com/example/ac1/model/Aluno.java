package com.example.ac1.model;

import com.fasterxml.jackson.annotation.JsonIgnore; // Import para evitar loop infinito no JSON

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_alunos")
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;

    private Integer anoIngresso;

    @ManyToOne
    @JoinColumn(name = "idCurso") 
    @JsonIgnore 
    private Curso curso;

    public Aluno() {}
    
    public Aluno(String nome, Integer anoIngresso, Curso curso) {
        this.nome = nome;
        this.anoIngresso = anoIngresso;
        this.curso = curso;
    }

   
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }

    public Integer getAnoIngresso() { return anoIngresso; }
    public void setAnoIngresso(Integer anoIngresso) { this.anoIngresso = anoIngresso; }
}