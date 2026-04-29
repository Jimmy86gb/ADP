package co.edu.udistrital.view;// PAQUETE: com.hospital.views

import co.edu.udistrital.controller.TurnoController; // 🔴 La Vista depende del Controlador

public class TurnoView {
    private TurnoController controller;

    public void setController(TurnoController controller) {
        this.controller = controller;
    }

    // Cuando el usuario presiona el botón, la vista llama al controlador
    public void alHacerClicEnGuardar() {
        controller.guardarTurno(); 
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println("UI: " + mensaje);
    }
}