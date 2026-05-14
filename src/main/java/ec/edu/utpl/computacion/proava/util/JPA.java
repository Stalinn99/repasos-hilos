package ec.edu.utpl.computacion.proava.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPA {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("BarberiaPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void close(){
        if (emf != null) emf.close();
    }
}