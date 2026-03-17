package acapoo1;

import acapoo1.modelo.InterpretadorNotas;
import acapoo1.modelo.InterpretadorOficial;
import acapoo1.persistencia.RepositorioEnMemoria;
import acapoo1.persistencia.RepositorioRegistros;
import acapoo1.vista.VentanaPrincipal;

import javax.swing.*;

/**
 * Punto de entrada de la aplicación. Instancia el repositorio y el interpretador
 * (inyección de dependencias / polimorfismo) y muestra la ventana principal.
 */
public class Main {

    public static void main(String[] args) {
        RepositorioRegistros repositorio = new RepositorioEnMemoria();
        InterpretadorNotas interpretador = new InterpretadorOficial();

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal(repositorio, interpretador);
            ventana.setVisible(true);
        });
    }
}
