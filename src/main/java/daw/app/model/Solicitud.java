package daw.app.model;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "solicitudes")
public class Solicitud implements Serializable {

    @ManyToOne
    @JoinColumn(name = "nombre_usuario")
    private daw.app.model.Usuario usuario;
    @ManyToOne
    @JoinColumn(name = "libro_ofrecido_id")
    private daw.app.model.Libro libroOfrecido;

    private String libroDeseado;
    private String comentarios;

    @Id
    @Column(length = 10) // código corto
    private String codigoSolicitud;

    private String fechaSolicitud;
    private boolean solicitudConfirmada;

    // Constructor vacío necesario para JPA/JSF
    public Solicitud() {}

    // Constructor con parámetros
    public Solicitud(Usuario usuario, Libro libroOfrecido, String libroDeseado, String comentarios, String codigoSolicitud, String fechaSolicitud) {
        this.usuario = usuario;
        this.libroOfrecido = libroOfrecido;
        this.libroDeseado = libroDeseado;
        this.comentarios = comentarios;
        this.codigoSolicitud = codigoSolicitud;
        this.fechaSolicitud = fechaSolicitud;
        this.solicitudConfirmada = false;
    }

    // Getters y Setters
    public Usuario getUsuario() {
        return usuario;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }


    public Libro getLibroOfrecido() { return libroOfrecido; }
    public void setLibroOfrecido(Libro libroOfrecido) { this.libroOfrecido = libroOfrecido; }

    public String getLibroDeseado() { return libroDeseado; }
    public void setLibroDeseado(String libroDeseado) { this.libroDeseado = libroDeseado; }

    public String getComentarios() { return comentarios; }
    public void setComentarios(String comentarios) { this.comentarios = comentarios; }

    public String getCodigoSolicitud() { return codigoSolicitud; }
    public void setCodigoSolicitud(String codigoSolicitud) { this.codigoSolicitud = codigoSolicitud; }

    public String getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(String fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }

    public boolean isSolicitudConfirmada() { return solicitudConfirmada; }
    public void setSolicitudConfirmada(boolean solicitudConfirmada) { this.solicitudConfirmada = solicitudConfirmada; }
}
