package daw.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.io.Serializable;

@Entity
public class Comentario implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Para generar un ID único automáticamente
    private String idCom;

    @NotNull(message = "El usuario no puede ser nulo")
    @ManyToOne // Relación con la entidad Usuario
    private Usuario usuario;

    @NotNull(message = "El libro no puede ser nulo")
    @ManyToOne // Relación con la entidad Libro
    private Libro libro;

    @NotBlank(message = "El texto del comentario no puede estar vacío")
    @Size(min = 5, max = 500, message = "El comentario debe tener entre 5 y 500 caracteres")
    private String texto;

    private Integer puntuacion;






    // Constructor vacío para JPA
    public Comentario() {
        puntuacion = null;
    }

    // Constructor con parámetros
    public Comentario(String idCom, Usuario usuario, Libro libro, String texto) {
        this.idCom = idCom;
        this.usuario = usuario;
        this.libro = libro;
        this.texto = texto;
    }

    // Getters y Setters
    public String getIdCom() {
        return idCom;
    }

    public void setIdCom(String idCom) {
        this.idCom = idCom;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Integer getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(Integer puntuacion) {
        this.puntuacion = puntuacion;
    }

    @Override
    public String toString() {
        return "Comentario{" +
                "idCom='" + idCom + '\'' +
                ", usuario=" + usuario +
                ", libro=" + libro +
                ", texto='" + texto + '\'' +
                '}';
    }
}

