package uth.hn.helpdesk.controller;

import uth.hn.helpdesk.model.Ticket;

public interface TicketsInteractor {
    void consultarTickets();
    void crearTicket(Ticket ticket);
    void actualizarTicket(Ticket ticket);
    void eliminarTicket(int id);
    void eliminarTickets(int[] ids);

    void consultarTicketsPorUsuario(String usuario);
    void consultarTicketsPorTecnico(String tecnico);
    void consultarTicketsPorEstado(String estado);

    void asignarTecnico(int idTicket, String tecnico);
    void cambiarEstado(int idTicket, String nuevoEstado);

    void generarReporteTicketsAbiertos();
    void generarReporteTicketsPorTecnico();
}
