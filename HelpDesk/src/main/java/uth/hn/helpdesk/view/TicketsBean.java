package uth.hn.helpdesk.view;

import uth.hn.helpdesk.controller.TicketsInteractor;
import uth.hn.helpdesk.controller.TicketsInteractorImpl;
import uth.hn.helpdesk.model.Ticket;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("TicketsBean")
@ViewScoped
public class TicketsBean implements Serializable, TicketsViewModel {
    private List<Ticket> tickets;
    private List<Ticket> selectedTickets;
    private Ticket selectedTicket;
    private TicketsInteractor controller;

    public TicketsBean() {
        this.tickets = new ArrayList<>();
        this.selectedTickets = new ArrayList<>();
        this.selectedTicket = null;
        controller = new TicketsInteractorImpl(this);
        controller.consultarTickets();
    }

    public void openNew() {
        this.selectedTicket = new Ticket();
    }

    public String getDeleteButtonMessage() {
        if (hasSelectedTickets()) {
            int size = this.selectedTickets.size();
            return size > 1 ? size + " tickets seleccionados" : "1 ticket seleccionado";
        }
        return "Eliminar";
    }

    public boolean hasSelectedTickets() {

        return this.selectedTickets != null && !this.selectedTickets.isEmpty();
    }


    public void guardarTicket() {
        if(this.selectedTicket.getId() == 0) {
            controller.crearTicket(this.selectedTicket);
        } else {
            controller.actualizarTicket(this.selectedTicket);
        }
    }

    public void eliminarTicket() {
        this.tickets.remove(this.selectedTicket);
        this.controller.eliminarTicket(this.selectedTicket.getId());
        this.selectedTicket = null;
    }

    public void eliminarTickets() {
        this.tickets.removeAll(this.selectedTickets);
        this.controller.eliminarTickets(this.selectedTickets.stream().mapToInt(Ticket::getId).toArray());
        this.selectedTickets = null;
    }

    private void mostrarMensaje(String mensaje, FacesMessage.Severity tipo) {
        FacesMessage message = new FacesMessage(tipo, mensaje, null);
        PrimeFaces.current().dialog().showMessageDynamic(message);
    }

    // Getters y Setters
    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public Ticket getSelectedTicket() {
        return selectedTicket;
    }

    public void setSelectedTicket(Ticket selectedTicket) {
        this.selectedTicket = selectedTicket;
    }

    public List<Ticket> getSelectedTickets() {
        return selectedTickets;
    }

    public void setSelectedTickets(List<Ticket> selectedTickets) {
        this.selectedTickets = selectedTickets;
    }

    // Métodos de la interfaz TicketsViewModel
    @Override
    public void mostrarTicketsDataTable(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    @Override
    public void refrescarPantalla() {
        controller.consultarTickets();
    }

    @Override
    public void mostrarMensajeExito(String mensaje) {
        mostrarMensaje(mensaje, FacesMessage.SEVERITY_INFO);
    }

    @Override
    public void mostrarMensajeError(String mensaje) {
        mostrarMensaje(mensaje, FacesMessage.SEVERITY_ERROR);
    }
}