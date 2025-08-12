package uth.hn.helpdesk.controller;

import uth.hn.helpdesk.model.Ticket;
import uth.hn.helpdesk.model.TicketsResponse;
import uth.hn.helpdesk.repository.DatabaseRepositoryImpl;
import uth.hn.helpdesk.view.TicketsViewModel;

public class TicketsInteractorImpl implements TicketsInteractor {
    private DatabaseRepositoryImpl repositorio;
    private TicketsViewModel vista;

    public TicketsInteractorImpl(TicketsViewModel vista) {
        this.vista = vista;
        this.repositorio = DatabaseRepositoryImpl.getInstance("https://apex.oracle.com", 3L);
    }

    @Override
    public void consultarTickets() {
        try {
            TicketsResponse response = this.repositorio.consultarTickets();
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                this.vista.mostrarMensajeError("No se encontraron tickets");
            } else {
                this.vista.mostrarTicketsDataTable(response.getItems());
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al consultar tickets: " + error.getMessage());
        }
    }

    @Override
    public void crearTicket(Ticket ticket) {
        try {
            boolean creado = this.repositorio.crearTicket(ticket);
            if (creado) {
                this.vista.mostrarMensajeExito("Ticket creado correctamente!");
                this.vista.refrescarPantalla();
            } else {
                this.vista.mostrarMensajeError("Error al crear el ticket");
            }
        } catch (Exception error) {
            error.printStackTrace();
            //this.vista.mostrarMensajeError("Error al crear ticket: " + error.getMessage());
        }
    }


    @Override
    public void actualizarTicket(Ticket ticket) {
        try {
            boolean modificado = this.repositorio.actualizarTicket(ticket);
            if (modificado) {
                this.vista.mostrarMensajeExito("Ticket actualizado correctamente!");
                this.vista.refrescarPantalla();
            } else {
                this.vista.mostrarMensajeError("Error al actualizar el ticket");
            }
        } catch (Exception error) {
            error.printStackTrace();
        }
    }

    @Override
    public void eliminarTicket(int id) {
        try {
            boolean eliminado = this.repositorio.eliminarTicket(id);
            if (eliminado) {
                this.vista.mostrarMensajeExito("Ticket eliminado correctamente!");
                this.vista.refrescarPantalla();
            } else {
                this.vista.mostrarMensajeError("Error al eliminar el ticket");
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al eliminar ticket: " + error.getMessage());
        }
    }

    @Override
    public void eliminarTickets(int[] ids) {
        try {
            for (int id : ids) {
                boolean eliminado = this.repositorio.eliminarTicket(id);
                if (!eliminado) {
                    this.vista.mostrarMensajeError("Error al eliminar el ticket con ID: " + id);
                    this.vista.refrescarPantalla();
                    return;
                }
            }
            this.vista.mostrarMensajeExito("Tickets eliminados correctamente!");
            this.vista.refrescarPantalla();
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al eliminar tickets: " + error.getMessage());
        }
    }

    // Métodos adicionales para tickets
    @Override
    public void consultarTicketsPorUsuario(String usuario) {
        try {
            TicketsResponse response = this.repositorio.consultarTicketsPorUsuario(usuario);
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                this.vista.mostrarMensajeError("No se encontraron tickets para el usuario");
            } else {
                this.vista.mostrarTicketsDataTable(response.getItems());
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al consultar tickets por usuario: " + error.getMessage());
        }
    }

    @Override
    public void consultarTicketsPorTecnico(String tecnico) {

    }

    @Override
    public void consultarTicketsPorEstado(String estado) {
        try {
            TicketsResponse response = this.repositorio.consultarTicketsPorEstado(estado);
            if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
                this.vista.mostrarMensajeError("No se encontraron tickets con estado " + estado);
            } else {
                this.vista.mostrarTicketsDataTable(response.getItems());
            }
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al consultar tickets por estado: " + error.getMessage());
        }
    }

    @Override
    public void asignarTecnico(int idTicket, String tecnico) {
        try {
            //boolean asignado = this.repositorio.asignarTecnico(idTicket, tecnico);
            //if (asignado) {
            //    this.vista.mostrarMensajeExito("Técnico asignado correctamente!");
            //    this.vista.refrescarPantalla();
            //} else {
            //    this.vista.mostrarMensajeError("Error al asignar técnico");
            //}
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al asignar técnico: " + error.getMessage());
        }
    }

    @Override
    public void cambiarEstado(int idTicket, String nuevoEstado) {
        try {
            //boolean cambiado = this.repositorio.cambiarEstado(idTicket, nuevoEstado);
            //if (cambiado) {
            //    this.vista.mostrarMensajeExito("Estado actualizado correctamente!");
            //   this.vista.refrescarPantalla();
            //} else {
            //    this.vista.mostrarMensajeError("Error al cambiar estado");
            //}
        } catch (Exception error) {
            error.printStackTrace();
            this.vista.mostrarMensajeError("Error al cambiar estado: " + error.getMessage());
        }
    }

    @Override
    public void generarReporteTicketsAbiertos() {

    }

    @Override
    public void generarReporteTicketsPorTecnico() {

    }
}