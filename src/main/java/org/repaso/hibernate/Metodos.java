package org.repaso.hibernate;

import org.hibernate.Session;
import org.repaso.model.Episodio;
import org.repaso.model.Serie;
import org.repaso.util.HibernateUtil;

public class Metodos {

    /**
     * C.Obtener series duplicados
     */
    public static void obtenerSeries(){

       try(Session session = HibernateUtil.getSessionFactory().openSession()){
           //Creo una series
           Serie serie = session.find(Serie.class,1);
           if(serie!=null){
               serie.get
           }
       }catch (RuntimeException e){
         System.out.println(e.getMessage());
       }


    }



}
