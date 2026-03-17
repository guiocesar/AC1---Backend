
package com.example.ac1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1.model.Aluno;
import com.example.ac1.model.Curso;
import com.example.ac1.repository.AlunoRepository;
import com.example.ac1.repository.CursoRepository;

@SpringBootApplication
public class Ac1Application {

 	public static void main(String[] args) {
        SpringApplication.run(Ac1Application.class, args);
    }

    @Bean
    public CommandLineRunner run(CursoRepository cursoRepo, AlunoRepository alunoRepo) {
        return args -> {
            
            Curso c1 = new Curso("Engenharia Civil");
            Curso c2 = new Curso("ADS");
			Curso c3 = new Curso("Psicologia");
			Curso c4 = new Curso("Enfermagem");
			Curso c5 = new Curso("Odonto");
			Curso c6 = new Curso("Engenharia da Computação");
            cursoRepo.inserir(c1);
            cursoRepo.inserir(c2);
			cursoRepo.inserir(c3);
			cursoRepo.inserir(c4);
			cursoRepo.inserir(c5);
			cursoRepo.inserir(c6);

            alunoRepo.inserir(new Aluno("Carlos Eduardo", 2023, c1));
            alunoRepo.inserir(new Aluno("Ana", 2022, c2));
			alunoRepo.inserir(new Aluno("Jaime", 2019, c3));
			alunoRepo.inserir(new Aluno("Hamilton", 2018, c4));
			alunoRepo.inserir(new Aluno("Tiago", 2026, c5));
			alunoRepo.inserir(new Aluno("Cleber", 2020, c6));

            System.out.println("\n--- LISTA DE CURSOS ---");
            cursoRepo.selecionarTodos().forEach(c -> System.out.println("ID: " + c.getId() + " | Nome: " + c.getNome()));

            System.out.println("\n--- LISTA DE ALUNOS ---");
            alunoRepo.selecionarTodos().forEach(a -> System.out.println("ID: " + a.getId() + " | Nome: " + a.getNome() + " | Curso: " + a.getCurso().getNome()));
        };
    }
}