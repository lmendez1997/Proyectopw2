package uth.hn.helpdesk.controller;

import uth.hn.helpdesk.model.Seguimiento;
import uth.hn.helpdesk.model.SeguimientosResponse;
import uth.hn.helpdesk.repository.DatabaseRepositoryImpl;
import uth.hn.helpdesk.view.SeguimientosViewModel;

public class SeguimientosInteractorImpl implements SeguimientosInteractor {

    private DatabaseRepositoryImpl repositorio;
    private SeguimientosViewModel vista;

    public SeguimientosInteractorImpl(SeguimientosViewModel vista) {
        this.vista = vista;
        this.repositorio = DatabaseRepositoryImpl.getInstance("https://apex.oracle.com", 3L);
    }

    @Override
    public void consultarSeguimientos() {
        try {
            SeguimientosResponse response = this.repositorio.consultarSeguimientos();
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                this.vista.mostrarMensajeError("No se encontraron seguimientos");
            } else {
                this.vista.mostrarSeguimientosDataTable(response.getItems());
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al consultar seguimientos: " + error.getMessage());
        }
    }

    @Override
    public void crearSeguimiento(Seguimiento seguimiento) {
        try {
            boolean creado = this.repositorio.crearSeguimiento(seguimiento);
            if (creado) {
                this.vista.mostrarMensajeExito("Seguimiento creado correctamente!");
                this.vista.refrescarPantalla();
            } else {
                this.vista.mostrarMensajeError("Error al crear el seguimiento");
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al crear seguimiento: " + error.getMessage());
        }
    }

    @Override
    public void actualizarSeguimiento(Seguimiento seguimiento) {
        try {
            boolean modificado = this.repositorio.actualizarSeguimiento(seguimiento);
            if (modificado) {
                this.vista.mostrarMensajeExito("Seguimiento actualizado correctamente!");
                this.vista.refrescarPantalla();
            } else {
                this.vista.mostrarMensajeError("Error al actualizar el seguimiento");
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al actualizar seguimiento: " + error.getMessage());
        }
    }



    // Puedes agregar métodos específicos si es necesario, siguiendo el patrón mostrado.
}
