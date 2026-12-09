package org.repaso.app;

import org.hibernate.Session;
import org.repaso.hibernate.Metodos;
import org.repaso.util.HibernateUtil;

import java.lang.reflect.Member;
import java.util.InputMismatchException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {

            System.out.println("Ejercicio 1 ");
            Metodos.obtenerSeries(10);

        }catch (InputMismatchException e){
            System.out.println(e.getCause().getMessage());
        }

    }
}
