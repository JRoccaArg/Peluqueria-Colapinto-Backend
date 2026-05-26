package com.pruebajava.persistencia;

import com.pruebajava.modelo.Turno;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TurnoDAO {

    public void guardar(Turno turno) {
        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(turno);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public static List<Turno> listarTodos() {
        EntityManager em = JpaUtil.getEntityManager();

        try {
            return em.createQuery("SELECT t FROM Turno t", Turno.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}