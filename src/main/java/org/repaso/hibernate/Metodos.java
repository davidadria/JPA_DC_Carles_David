package org.repaso.hibernate;

import org.hibernate.Session;
import org.repaso.model.Episodio;
import org.repaso.model.Serie;
import org.repaso.util.HibernateUtil;

import java.util.List;

public class Metodos {

    /**
     * C.Obtener series duplicados
     */
    public static void obtenerSeries(int minimo){

       try(Session session = HibernateUtil.getSessionFactory().openSession()){
               String jpql = "SELECT DISTINCT s FROM Serie s " +
                       "JOIN s.episodios e " +
                       "WHERE e.duracionMinutos > :minimo";

               List<Serie> series = session.createQuery(jpql, Serie.class)
                       .setParameter("minimo", minimo)
                       .getResultList();

               for (Serie s : series) {
                   System.out.println(s.getTitulo());
               }

       }catch (RuntimeException e){
         System.out.println(e.getMessage());
       }


    }



}
