package co.edu.udistrital.view;// PAQUETE: com.hospital.views

import co.edu.udistrital.controller.TurnoController; // 🔴 La Vista depende del Controlador

public class TurnoView {
    // 2. La vista ahora depende de la interfaz, no del controlador
    private ITurnoListener listener; 

    public void setListener(ITurnoListener listener) {
        this.listener = listener;
    }

    public void alHacerClicEnGuardar() {
        if (listener != null) {
            listener.onGuardarTurno();
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println("UI: " + mensaje);
    }
}