package uth.hn.helpdesk.controller;

import uth.hn.helpdesk.model.Seguimiento;

public interface SeguimientosInteractor {

    void consultarSeguimientos();
    void crearSeguimiento(Seguimiento seguimiento);
    void actualizarSeguimiento(Seguimiento seguimiento);

}


