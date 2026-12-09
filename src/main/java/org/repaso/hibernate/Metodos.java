package org.repaso.hibernate;

import org.hibernate.Session;
import org.repaso.model.Serie;
import org.repaso.util.HibernateUtil;

import java.util.List;

public class Metodos {
    // metodo A
    public void filtrarAnioEstreno(int anio_buscar) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            String jpql = "select s from Serie s where s.anio_estreno < :anio";
            List<Serie> result = session.createQuery(jpql, Serie.class)
                    .setParameter("anio", anio_buscar)
                    .getResultList();

            for (Serie s : result) {
                System.out.println("ID: " + s.getId() + " -> " + s.getTitulo() + " -> " + s.getAnio_estreno());
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        } finally {
            System.out.println("Fin del metodo A");
        }
    }
}
