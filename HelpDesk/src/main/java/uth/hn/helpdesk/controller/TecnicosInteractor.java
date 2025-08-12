package uth.hn.helpdesk.controller;

import uth.hn.helpdesk.model.Tecnico;

public interface TecnicosInteractor {

    void consultarTecnicos();
    void crearTecnico(Tecnico tecnico);
    void actualizarTecnico(Tecnico tecnico);
    void eliminarTecnico(int id);
    void eliminarTecnicos(int[] ids);
}
