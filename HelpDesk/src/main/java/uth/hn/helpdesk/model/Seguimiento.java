package uth.hn.helpdesk.model;

import java.io.Serializable;
import java.util.Date;

public class Seguimiento implements Serializable {
    private int id;
    private int idTicket;       // ID_TICKET NUMBER NOT NULL
    private Date fecha;         // FECHA DATE NOT NULL
    private String comentario;  // COMENTARIO VARCHAR2(200 CHAR) NOT NULL
    private String autor;       // AUTOR VARCHAR2(50 CHAR) NOT NULL
    private String estado;      // ESTADO VARCHAR2(50) DEFAULT 'En Progreso' NOT NULL

    public Seguimiento() {
        this.id = 0;
        this.idTicket = 0;
        this.fecha = new Date();
        this.comentario = "";
        this.autor = "";
        this.estado = "En Progreso";
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdTicket() {
        return idTicket;
    }

    public void setIdTicket(int idTicket) {
        this.idTicket = idTicket;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Seguimiento{" +
                "id=" + id +
                ", idTicket=" + idTicket +
                ", fecha=" + fecha +
                ", comentario='" + comentario + '\'' +
                ", autor='" + autor + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
