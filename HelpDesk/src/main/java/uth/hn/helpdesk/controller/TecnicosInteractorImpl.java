package uth.hn.helpdesk.controller;

import uth.hn.helpdesk.model.Tecnico;
import uth.hn.helpdesk.model.TecnicosResponse;
import uth.hn.helpdesk.repository.DatabaseRepositoryImpl;
import uth.hn.helpdesk.view.TecnicoViewModel;

public class TecnicosInteractorImpl implements TecnicosInteractor {

    private DatabaseRepositoryImpl repositorio;
    private TecnicoViewModel vista;

    public TecnicosInteractorImpl(TecnicoViewModel vista) {
        this.vista = vista;
        this.repositorio = DatabaseRepositoryImpl.getInstance("https://apex.oracle.com", 3L);
    }

    @Override
    public void consultarTecnicos() {
        try {
            TecnicosResponse response = this.repositorio.consultarTecnicos();
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                this.vista.mostrarMensajeError("No se encontraron técnicos");
            } else {
                this.vista.mostrarTecnicosDataTable(response.getItems());
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al consultar técnicos: " + error.getMessage());
        }
    }


    @Override
    public void crearTecnico(Tecnico tecnico) {
        try {
            boolean creado = this.repositorio.crearTecnico(tecnico);
            if (creado) {
                this.vista.mostrarMensajeExito("Técnico creado correctamente!");
                this.vista.refrescarPantalla();
            } else {
                this.vista.mostrarMensajeError("Error al crear el técnico");
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al crear técnico: " + error.getMessage());
        }
    }

    @Override
    public void actualizarTecnico(Tecnico tecnico) {
        try {
            boolean actualizado = this.repositorio.actualizarTecnico(tecnico);
            if (actualizado) {
                this.vista.mostrarMensajeExito("Técnico actualizado correctamente!");
                this.vista.refrescarPantalla();
            } else {
                this.vista.mostrarMensajeError("Error al actualizar el técnico");
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al actualizar técnico: " + error.getMessage());
        }
    }

    @Override
    public void eliminarTecnico(int id) {
        try {
            boolean eliminado = this.repositorio.eliminarTecnico(id);
            if (eliminado) {
                this.vista.mostrarMensajeExito("Técnico eliminado correctamente!");
                this.vista.refrescarPantalla();
            } else {
                this.vista.mostrarMensajeError("Error al eliminar el técnico");
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al eliminar técnico: " + error.getMessage());
        }
    }

    @Override
    public void eliminarTecnicos(int[] ids) {
        try {
            for (int id : ids) {
                boolean eliminado = this.repositorio.eliminarTecnico(id);
                if (!eliminado) {
                    this.vista.mostrarMensajeError("Error al eliminar el técnico con ID: " + id);
                    this.vista.refrescarPantalla();
                    return;
                }
            }
            this.vista.mostrarMensajeExito("Técnicos eliminados correctamente!");
            this.vista.refrescarPantalla();
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al eliminar técnicos: " + error.getMessage());
        }
    }


}

