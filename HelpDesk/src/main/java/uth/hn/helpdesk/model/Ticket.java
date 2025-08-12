package uth.hn.helpdesk.model;

import java.io.Serializable;
import java.util.Date;

public class Ticket implements Serializable {
    private int id;
    private String usuario;  // Cambiado de int id_usuario a String usuario
    private String tecnico;  // Cambiado de int id_tecnico a String tecnico
    private String titulo;
    private String descripcion;
    private String estado; // "Abierto", "En progreso", "Cerrado"
    private Date fecha_creacion;
    private Date fecha_cierre;

    public Ticket() {
        this.id = 0;
        this.usuario = "";
        this.tecnico = "";
        this.titulo = "";
        this.descripcion = "";
        this.estado = "Abierto";
        this.fecha_creacion = new Date();
        this.fecha_cierre = null;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getTecnico() {
        return tecnico;
    }

    public void setTecnico(String tecnico) {
        this.tecnico = tecnico;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
        // Si el estado es "Cerrado" y no hay fecha de cierre, establecerla
        if ("Cerrado".equals(estado) && this.fecha_cierre == null) {
            this.fecha_cierre = new Date();
        }
    }

    public Date getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(Date fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public Date getFecha_cierre() {
        return fecha_cierre;
    }

    public void setFecha_cierre(Date fecha_cierre) {
        this.fecha_cierre = fecha_cierre;
        // Si se establece fecha de cierre, asegurarse que el estado sea "Cerrado"
        if (fecha_cierre != null && !"Cerrado".equals(this.estado)) {
            this.estado = "Cerrado";
        }
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", usuario='" + usuario + '\'' +
                ", tecnico='" + tecnico + '\'' +
                ", titulo='" + titulo + '\'' +
                ", estado='" + estado + '\'' +
                ", fecha_creacion=" + fecha_creacion +
                ", fecha_cierre=" + fecha_cierre +
                '}';
    }
}