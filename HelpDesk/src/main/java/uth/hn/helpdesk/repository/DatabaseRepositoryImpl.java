package uth.hn.helpdesk.repository;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import uth.hn.helpdesk.model.Ticket;
import uth.hn.helpdesk.model.TicketsResponse;
import uth.hn.helpdesk.model.Tecnico;
import uth.hn.helpdesk.model.TecnicosResponse;
import uth.hn.helpdesk.model.Seguimiento;
import uth.hn.helpdesk.model.SeguimientosResponse;

import java.io.IOException;

public class DatabaseRepositoryImpl {
    private static DatabaseRepositoryImpl instance;
    private DatabaseClient client;

    private DatabaseRepositoryImpl(String url, Long timeout) {
        client = new DatabaseClient(url, timeout);
    }

    // Patrón Singleton
    public static DatabaseRepositoryImpl getInstance(String url, Long timeout) {
        if(instance == null) {
            synchronized (DatabaseRepositoryImpl.class) {
                if(instance == null) {
                    instance = new DatabaseRepositoryImpl(url, timeout);
                }
            }
        }
        return instance;
    }

    // Consultar todos los tickets
    public TicketsResponse consultarTickets() throws IOException {
        Call<TicketsResponse> call = client.getInstance().listTickets();
        Response<TicketsResponse> response = call.execute();
        if(response.isSuccessful()) {
            return response.body();
        } else {
            return null;
        }
    }

    public boolean crearTicket(Ticket nuevo) throws IOException {
        Call<ResponseBody> call = client.getInstance().createTicket(nuevo);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    //No me esta funcionando actualizar
    public boolean actualizarTicket(Ticket existente) throws IOException {
        Call<ResponseBody> call = client.getInstance().updateTicket(existente);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean eliminarTicket(int id) throws IOException {
        Call<ResponseBody> call = client.getInstance().deleteTicket(id);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    // Consultar tickets por usuario
    public TicketsResponse consultarTicketsPorUsuario(String usuario) throws IOException {
        Call<TicketsResponse> call = client.getInstance().getTicketsByUsuario(usuario);
        Response<TicketsResponse> response = call.execute();
        if(response.isSuccessful()) {
            return response.body();
        } else {
            return null;
        }
    }

    // Consultar tickets por técnico
    public TicketsResponse consultarTicketsPorTecnico(String tecnico) throws IOException {
        Call<TicketsResponse> call = client.getInstance().getTicketsByTecnico(tecnico);
        Response<TicketsResponse> response = call.execute();
        if(response.isSuccessful()) {
            return response.body();
        } else {
            return null;
        }
    }

    // Consultar tickets por estado
    public TicketsResponse consultarTicketsPorEstado(String estado) throws IOException {
        Call<TicketsResponse> call = client.getInstance().getTicketsByEstado(estado);
        Response<TicketsResponse> response = call.execute();
        if(response.isSuccessful()) {
            return response.body();
        } else {
            return null;
        }
    }

                //  APARTADO DE LA VENTANA TECNICO

    // Consultar todos los técnicos
    public TecnicosResponse consultarTecnicos() throws IOException {
        Call<TecnicosResponse> call = client.getInstance().listTecnicos();
        Response<TecnicosResponse> response = call.execute();
        if (response.isSuccessful()) {
            return response.body();
        } else {
            return null;
        }
    }


    public boolean crearTecnico(Tecnico nuevo) throws IOException {
        Call<ResponseBody> call = client.getInstance().createTecnico(nuevo);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    public boolean actualizarTecnico(Tecnico existente) throws IOException {
        Call<ResponseBody> call = client.getInstance().updateTecnico(existente);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }


    public boolean eliminarTecnico(int id) throws IOException {
        Call<ResponseBody> call = client.getInstance().deleteTecnico(id);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }


    //          SEGUIMIENTOS

    // Consultar todos los seguimientos
    public SeguimientosResponse consultarSeguimientos() throws IOException {
        Call<SeguimientosResponse> call = client.getInstance().listSeguimientos();
        Response<SeguimientosResponse> response = call.execute();
        if (response.isSuccessful()) {
            return response.body();
        } else {
            return null;
        }
    }

    public boolean crearSeguimiento(Seguimiento nuevo) throws IOException {
        Call<ResponseBody> call = client.getInstance().createSeguimiento(nuevo);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }

    // Actualizar seguimiento
    public boolean actualizarSeguimiento(Seguimiento existente) throws IOException {
        Call<ResponseBody> call = client.getInstance().updateSeguimiento(existente);
        Response<ResponseBody> response = call.execute();
        return response.isSuccessful();
    }



}