package org.repaso.app;

import org.repaso.hibernate.Metodos;

public class Main {
    static void main() {
        Metodos m = new Metodos();

        // metodo A
        m.filtrarAnioEstreno(2024); // 2
        m.filtrarAnioEstreno(2018); // 0

        m.mostrarDTO();
    }
}
