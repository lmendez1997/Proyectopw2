package uth.hn.helpdesk.view;

import uth.hn.helpdesk.model.Seguimiento;
import java.util.List;

public interface SeguimientosViewModel {

    void mostrarSeguimientosDataTable(List<Seguimiento> seguimientos);
    void refrescarPantalla();
    void mostrarMensajeExito(String mensaje);
    void mostrarMensajeError(String mensaje);

    //void mostrarDetalleTicket(Ticket ticket);
    //void mostrarSinTickets();


}