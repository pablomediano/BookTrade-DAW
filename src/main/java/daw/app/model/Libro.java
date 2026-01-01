package daw.app.model;

import jakarta.enterprise.context.SessionScoped;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.Size;

import java.io.Serializable;
@Entity
public class Libro implements Serializable {
    @Size(min = 1, max = 100, message = "La longitud ${validatedValue} debe estar entre {min} y {max} caracteres")
    private String titulo;
    @Size(min = 1, max = 100, message = "La longitud ${validatedValue} debe estar entre {min} y {max} caracteres")
    private String autor;
    private String descripcion;
    @ManyToOne
    @JoinColumn(name = "nombre_usuario")
    private daw.app.model.Usuario usuario;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigoLibro; // Código único para cada solicitud
    private String estado;

    /**
     * Contructor por defecto
     */
    public Libro() {
        this.titulo = "";
        this.autor = "";
        this.descripcion = "";
        this.estado = "";
        this.usuario = null;
    }

    /**
     * Constructor parametrizado
     * @param titulo
     * @param autor
     * @param descripcion
     * @param user
     * @param codigoLibro
     */
    public Libro(String titulo, String autor, String descripcion, Usuario user, Integer codigoLibro, String estado) {
        this.titulo = titulo;
        this.autor = autor;
        this.descripcion = descripcion;
        this.usuario = user;
        this.codigoLibro = codigoLibro;
        this.estado = estado;
    }

    /**
     * Contructor copia
     * @param libro
     */
    public Libro(Libro libro) {
        this.titulo = libro.titulo;
        this.autor = libro.autor;
        this.descripcion = libro.descripcion;
        this.usuario = libro.usuario;
        this.codigoLibro = libro.codigoLibro;
        this.estado = libro.estado;
    }

    // Getters y Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario user) {
        this.usuario = user;
    }

    public Integer getId() {
        return codigoLibro;
    }

    public void setId(Integer codigoLibro) {
        this.codigoLibro = codigoLibro;
    }


    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean equals(Object object) {
        if (!(object instanceof Libro)) {
            return false;
        }
        Libro other = (Libro) object;
        return this.codigoLibro == other.codigoLibro;
    }

    public int hashCode() {
        int hash = 7;
        hash = 11 * hash + this.codigoLibro;
        return hash;
    }

}