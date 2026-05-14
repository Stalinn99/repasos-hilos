package ec.edu.utpl.computacion.proava.controller;

import ec.edu.utpl.computacion.proava.model.Servicio;
import ec.edu.utpl.computacion.proava.util.JPA;
import ec.edu.utpl.computacion.proava.view.ServicioView;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class ServicioController {
    private ServicioView vista = new ServicioView();

    public void ejecutarInsercionAsincrona(Servicio s) {
        Thread hilo = new Thread(() -> {
            vista.mostrarMensaje("Hilo " + Thread.currentThread().getName() + " procesando: " + s.getNombre());

            EntityManager em = JPA.getEntityManager();
            EntityTransaction tx = em.getTransaction();

            try {
                tx.begin();
                em.persist(s);
                tx.commit();
                vista.mostrarMensaje("Guardado exitoso: " + s.getNombre());
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                vista.mostrarError("Error al guardar " + s.getNombre() + ": " + e.getMessage());
            } finally {
                em.close();
            }
        });
        hilo.start();
    }
}