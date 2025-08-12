package uth.hn.helpdesk.view;

import uth.hn.helpdesk.controller.TecnicosInteractor;
import uth.hn.helpdesk.controller.TecnicosInteractorImpl;
import uth.hn.helpdesk.model.Tecnico;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Named("TecnicoBean")
@ViewScoped
public class TecnicoBean implements Serializable, TecnicoViewModel{

    private List<Tecnico> tecnicos;
    private List<Tecnico> selectedTecnicos;
    private Tecnico selectedTecnico;
    private TecnicosInteractor controller;

    public TecnicoBean() {
        this.tecnicos = new ArrayList<>();
        this.selectedTecnicos = new ArrayList<>();
        this.selectedTecnico = null;
        controller = new TecnicosInteractorImpl(this);
        controller.consultarTecnicos();
    }

    public void openNew() {
        this.selectedTecnico = new Tecnico();
    }

    public String getDeleteButtonMessage() {
        if (hasSelectedTecnicos()) {
            int size = this.selectedTecnicos.size();
            return size > 1 ? size + " técnicos seleccionados" : "1 técnico seleccionado";
        }
        return "Eliminar";
    }

    public boolean hasSelectedTecnicos() {
        return this.selectedTecnicos != null && !this.selectedTecnicos.isEmpty();
    }


    public void guardarTecnico() {
        if (this.selectedTecnico.getId() == 0) {
            controller.crearTecnico(this.selectedTecnico);
        } else {
            controller.actualizarTecnico(this.selectedTecnico);
        }
    }

    public void eliminarTecnico() {
        this.tecnicos.remove(this.selectedTecnico);
        this.controller.eliminarTecnico(this.selectedTecnico.getId());
        this.selectedTecnico = null;
    }

    public void eliminarTecnicos() {
        this.tecnicos.removeAll(this.selectedTecnicos);
        this.controller.eliminarTecnicos(this.selectedTecnicos.stream().mapToInt(Tecnico::getId).toArray());
        this.selectedTecnicos = null;
    }

    private void mostrarMensaje(String mensaje, FacesMessage.Severity tipo) {
        FacesMessage message = new FacesMessage(tipo, mensaje, null);
        PrimeFaces.current().dialog().showMessageDynamic(message);
    }

    // Getters y Setters
    public List<Tecnico> getTecnicos() {
        return tecnicos;
    }

    public void setTecnicos(List<Tecnico> tecnicos) {
        this.tecnicos = tecnicos;
    }

    public Tecnico getSelectedTecnico() {
        if (selectedTecnico == null) {
            selectedTecnico = new Tecnico();
        }
        return selectedTecnico;
    }

    public void setSelectedTecnico(Tecnico selectedTecnico) {
        this.selectedTecnico = selectedTecnico;
    }

    public List<Tecnico> getSelectedTecnicos() {
        return selectedTecnicos;
    }

    public void setSelectedTecnicos(List<Tecnico> selectedTecnicos) {
        this.selectedTecnicos = selectedTecnicos;
    }


    @Override
    public void mostrarTecnicosDataTable(List<Tecnico> tecnicos) {
        this.tecnicos = tecnicos;
    }

    @Override
    public void refrescarPantalla() {
        controller.consultarTecnicos();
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


