package uth.hn.helpdesk.view;

import uth.hn.helpdesk.model.Ticket;
import java.util.List;

public interface TicketsViewModel {
    void mostrarTicketsDataTable(List<Ticket> tickets);
    void refrescarPantalla();
    void mostrarMensajeExito(String mensaje);
    void mostrarMensajeError(String mensaje);

    //void mostrarDetalleTicket(Ticket ticket);
    //void mostrarSinTickets();
    //void actualizarTicketEnVista(Ticket ticketActualizado);
    //void eliminarTicketDeVista(int idTicket);
}