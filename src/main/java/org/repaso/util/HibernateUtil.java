package org.repaso.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.repaso.model.Episodio;
import org.repaso.model.Serie;

public class HibernateUtil {
    private static final SessionFactory SESSION_FACTORY = new Configuration()
            .addAnnotatedClass(Serie.class)
            .addAnnotatedClass(Episodio.class)
            .buildSessionFactory();

    private HibernateUtil() {}

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        SESSION_FACTORY.close();
    }



}
