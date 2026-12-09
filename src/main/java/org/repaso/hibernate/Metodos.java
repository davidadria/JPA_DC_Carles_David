package org.repaso.hibernate;

import org.hibernate.Session;
import org.repaso.dto.EpisodioFichaDTO;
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
        }
    }

    // metodo B
    public void mostrarDTO() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String jpql = "select new org.repaso.dto.EpisodioFichaDTO(e.titulo, s.titulo) from Episodio e join e.serie s order by e.id ASC";

            List<EpisodioFichaDTO> fichas = session.createQuery(jpql, EpisodioFichaDTO.class)
                    .getResultList();

            for (EpisodioFichaDTO ficha : fichas) {
                System.out.println(ficha.tituloEpisodio() + " | " + ficha.tituloSerie());
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
