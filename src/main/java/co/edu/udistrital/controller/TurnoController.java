package co.edu.udistrital.controller;// PAQUETE: com.edu.udistrital.controller
import co.edu.udistrital.view.TurnoView; // 🔴 El Controlador depende de la Vista (¡CICLO!)

public class TurnoController {
    private TurnoView view;

    public TurnoController(TurnoView view) {
        this.view = view;
    }

    // El controlador hace la lógica y luego actualiza la vista
    public void guardarTurno() {
        // ... lógica para guardar en base de datos ...
        view.mostrarMensaje("Turno guardado con éxito");
    }
}