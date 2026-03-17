package com.example.ac1.repository;

import com.example.ac1.model.Aluno;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@Repository
public class AlunoRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void inserir(Aluno aluno) { em.persist(aluno); }

    @Transactional
    public void editar(Aluno aluno) { em.merge(aluno); }

    @Transactional
    public void excluir(Long id) {
        Aluno a = selecionarPorId(id);
        if (a != null) em.remove(a);
    }

    public Aluno selecionarPorId(Long id) { return em.find(Aluno.class, id); }

    public List<Aluno> selecionarTodos() {
        return em.createQuery("SELECT a FROM Aluno a", Aluno.class).getResultList();
    }
}