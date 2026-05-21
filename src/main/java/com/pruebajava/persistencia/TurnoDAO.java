package com.pruebajava.persistencia;

import com.pruebajava.modelo.Turno;
import jakarta.persistence.EntityManager;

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
}