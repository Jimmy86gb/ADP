package co.edu.udistrital;

import co.edu.udistrital.controller.TurnoController;
import co.edu.udistrital.view.TurnoView;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Iniciando Sistema del Hospital ---");

        // 1. Creamos la Vista (La interfaz gráfica)
        TurnoView vista = new TurnoView();

        // 2. Creamos el Controlador y le pasamos la Vista
        // Al hacer esto, el Controlador se suscribe a los eventos de la Vista
        TurnoController controlador = new TurnoController(vista);
        vista.setController(controlador);

        // 3. Simulamos la interacción del usuario
        System.out.println("\n[Usuario hace clic en el botón 'Guardar Turno']");
        vista.alHacerClicEnGuardar();
    }
}