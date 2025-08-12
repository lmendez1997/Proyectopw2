package uth.hn.helpdesk.view;

import uth.hn.helpdesk.controller.SeguimientosInteractor;
import uth.hn.helpdesk.controller.SeguimientosInteractorImpl;
import uth.hn.helpdesk.model.Seguimiento;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("SeguimientoBean")
@ViewScoped
public class SeguimientoBean implements Serializable, SeguimientosViewModel {

    private List<Seguimiento> seguimientos;
    private Seguimiento selectedSeguimiento;
    private SeguimientosInteractor controller;

    public SeguimientoBean() {
        this.seguimientos = new ArrayList<>();
        this.selectedSeguimiento = null;
        controller = new SeguimientosInteractorImpl(this);
        controller.consultarSeguimientos();
    }

    public void openNew() {
        this.selectedSeguimiento = new Seguimiento();
    }

    public void guardarSeguimiento() {
        if (this.selectedSeguimiento.getId() == 0) {
            controller.crearSeguimiento(this.selectedSeguimiento);
        } else {
            controller.actualizarSeguimiento(this.selectedSeguimiento);
        }
    }

    private void mostrarMensaje(String mensaje, FacesMessage.Severity tipo) {
        FacesMessage message = new FacesMessage(tipo, mensaje, null);
        PrimeFaces.current().dialog().showMessageDynamic(message);
    }

    // Getters y Setters
    public List<Seguimiento> getSeguimientos() {
        return seguimientos;
    }

    public void setSeguimientos(List<Seguimiento> seguimientos) {
        this.seguimientos = seguimientos;
    }

    public Seguimiento getSelectedSeguimiento() {
        if (selectedSeguimiento == null) {
            selectedSeguimiento = new Seguimiento();
        }
        return selectedSeguimiento;
    }

    public void setSelectedSeguimiento(Seguimiento selectedSeguimiento) {
        this.selectedSeguimiento = selectedSeguimiento;
    }

    // Métodos para la comunicación con la vista (interfaz)
    public void mostrarSeguimientosDataTable(List<Seguimiento> seguimientos) {
        this.seguimientos = seguimientos;
    }

    public void refrescarPantalla() {
        controller.consultarSeguimientos();
    }

    public void mostrarMensajeExito(String mensaje) {
        mostrarMensaje(mensaje, FacesMessage.SEVERITY_INFO);
    }

    public void mostrarMensajeError(String mensaje) {
        mostrarMensaje(mensaje, FacesMessage.SEVERITY_ERROR);
    }
}
