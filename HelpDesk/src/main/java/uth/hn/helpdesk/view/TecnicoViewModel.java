package uth.hn.helpdesk.view;

import uth.hn.helpdesk.model.Tecnico;

import java.util.List;

public interface TecnicoViewModel {

        void mostrarTecnicosDataTable(List<Tecnico> tecnicos);
        void refrescarPantalla();
        void mostrarMensajeExito(String mensaje);
        void mostrarMensajeError(String mensaje);

}
