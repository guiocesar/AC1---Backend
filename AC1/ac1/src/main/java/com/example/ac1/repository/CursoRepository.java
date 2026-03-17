package com.example.ac1.repository;

import com.example.ac1.model.Curso;
import org.springframework.stereotype.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@Repository
public class CursoRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void inserir(Curso curso) { em.persist(curso); }

    @Transactional
    public void editar(Curso curso) { em.merge(curso); }

    @Transactional
    public void excluir(Long id) {
        Curso c = selecionarPorId(id);
        if (c != null) em.remove(c);
    }

    public Curso selecionarPorId(Long id) { return em.find(Curso.class, id); }

    public List<Curso> selecionarTodos() {
        return em.createQuery("SELECT c FROM Curso c", Curso.class).getResultList();
    }
}