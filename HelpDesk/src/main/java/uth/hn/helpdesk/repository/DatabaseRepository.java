    package uth.hn.helpdesk.repository;

    import uth.hn.helpdesk.model.*;
    import okhttp3.ResponseBody;
    import retrofit2.Call;
    import retrofit2.http.*;

    public interface DatabaseRepository {
        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @GET("/pls/apex/uthdb_lmendez/apphelpdesk/tickets")
        Call<TicketsResponse> listTickets();

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @POST("/pls/apex/uthdb_lmendez/apphelpdesk/tickets")
        Call<ResponseBody> createTicket(@Body Ticket ticket);

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @PUT("/pls/apex/uthdb_lmendez/apphelpdesk/tickets")
        Call<ResponseBody> updateTicket(@Body Ticket ticket);

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @DELETE("/pls/apex/uthdb_lmendez/apphelpdesk/tickets")
        Call<ResponseBody> deleteTicket(@Query("id") int id);



/*
        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @DELETE("/pls/apex/ingenieria_uth/apphelpdesk/tickets/{id}")
        Call<ResponseBody> deleteTicket(@Path("id") int id);
*/

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @GET("/pls/apex/ingenieria_uth/apphelpdesk/tickets/{id}")
        Call<Ticket> getTicket(@Path("id") int id);


        // Endpoints adicionales para tickets
        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @GET("/pls/apex/ingenieria_uth/apphelpdesk/tickets/usuario/{usuario}")
        Call<TicketsResponse> getTicketsByUsuario(@Path("usuario") String usuario);

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @GET("/pls/apex/ingenieria_uth/apphelpdesk/tickets/tecnico/{tecnico}")
        Call<TicketsResponse> getTicketsByTecnico(@Path("tecnico") String tecnico);

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @GET("/pls/apex/ingenieria_uth/apphelpdesk/tickets/estado/{estado}")
        Call<TicketsResponse> getTicketsByEstado(@Path("estado") String estado);


        //              TECNICO

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @GET("/pls/apex/uthdb_lmendez/apphelpdesk/tecnicos")
        Call<TecnicosResponse> listTecnicos();

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @POST("/pls/apex/uthdb_lmendez/apphelpdesk/tecnicos")
        Call<ResponseBody> createTecnico(@Body Tecnico tecnico);

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @PUT("/pls/apex/uthdb_lmendez/apphelpdesk/tecnicos")
        Call<ResponseBody> updateTecnico(@Body Tecnico tecnico);

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @DELETE("/pls/apex/uthdb_lmendez/apphelpdesk/tecnicos")
        Call<ResponseBody> deleteTecnico(@Query("id") int id);


        //   SEGUIMIENTOS

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @GET("/pls/apex/uthdb_lmendez/apphelpdesk/seguimientos")
        Call<SeguimientosResponse> listSeguimientos();

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @POST("/pls/apex/uthdb_lmendez/apphelpdesk/seguimientos")
        Call<ResponseBody> createSeguimiento(@Body Seguimiento seguimiento);

        @Headers({
                "Accept: application/json",
                "User-Agent: HelpDesk-App"
        })
        @PUT("/pls/apex/uthdb_lmendez/apphelpdesk/seguimientos")
        Call<ResponseBody> updateSeguimiento(@Body Seguimiento seguimiento);

    }
