package co.edu.udistrital.controller;// PAQUETE: co.udistrital.controller;

import co.edu.udistrital.view.TurnoView;
import co.edu.udistrital.view.ITurnoListener; // Dependencia unidireccional (Controlador -> Vista)

// 3. El Controlador implementa la interfaz de la Vista
public class TurnoController implements ITurnoListener {
    private TurnoView view;

    public TurnoController(TurnoView view) {
        this.view = view;
        this.view.setListener(this); // El controlador se suscribe a la vista
    }

    @Override
    public void onGuardarTurno() {
        // ... lógica para guardar en base de datos ...
        view.mostrarMensaje("Turno guardado con éxito");
    }
}