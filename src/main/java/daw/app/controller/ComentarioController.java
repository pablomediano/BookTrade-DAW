package daw.app.controller;

import daw.app.model.Comentario;
import daw.app.model.Libro;
import daw.app.model.Usuario;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import daw.app.model.dao.IComentarioDAO;
import daw.app.model.dao.ILibrosDAO;
import daw.app.model.dao.IUsuarioDAO;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.SecurityContext;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import daw.app.model.dao.DAOJpa;

import java.security.Principal;
import java.util.List;
import jakarta.annotation.PostConstruct;


@Named("ctrlComentarios")
@ViewScoped

public class ComentarioController implements Serializable {

    @Inject @DAOJpa
    private IComentarioDAO comentarioDAO;

    @Inject @DAOJpa
    private IUsuarioDAO usuarioDAO;

    @Inject @DAOJpa
    private ILibrosDAO libroDAO;

    @Inject
    FacesContext fc;

    @Inject
    private SecurityContext sc;

    private Comentario comentario = new Comentario();

    @NotNull(message = "El usuario no puede ser nulo")
    private String idUsuario;

    @Inject
    private daw.app.service.NotificacionService notificacionService;
    @NotNull(message = "El libro no puede ser nulo")
    private String idLibro;

    private String idComentarioEditar;

    public List<Usuario> getUsuarios() {
        return usuarioDAO.listarTodos();
    }

    public List<Libro> getLibros() {
        return libroDAO.buscaTodos();
    }


    @PostConstruct
    public void init() {
        comentario = new Comentario();

        String idLibro = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("idLibro");
        if (idLibro != null) {
            comentario.setLibro(libroDAO.buscaId(Integer.parseInt(idLibro)));
        }

        String nombreUsuario = FacesContext.getCurrentInstance().getExternalContext().getRemoteUser();
        if (nombreUsuario != null) {
            comentario.setUsuario(usuarioDAO.buscarPorNombreUsuario(nombreUsuario));
        }
    }

    public String guardarComentario() {
        Principal principal = sc.getCallerPrincipal();
        if (principal != null) {
            Usuario u = usuarioDAO.buscarPorNombreUsuario(principal.getName());
            if (comentario.getLibro() != null) {
                comentario.setUsuario(u); // Asignar el usuario al comentario
                comentarioDAO.guardarComentario(comentario);

                // Enviar notificación (similar a crea())
                String mensaje = "El usuario " + u.getNombreUsuario() + " ha añadido un comentario al libro \"" + comentario.getLibro().getTitulo() + "\".";
                notificacionService.enviarMensaje(mensaje, u.getNombreUsuario());

                return "visualizaLibro?faces-redirect=true&id=" + comentario.getLibro().getId();
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Libro no encontrado."));
                return null;
            }
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Usuario no autenticado."));
            return null;
        }
    }



    public List<Comentario> getComentarios(Integer _idLibro) {

        return comentarioDAO.obtenerComentarios(_idLibro);
    }


    public Comentario getComentario() {
        return comentario;
    }

    public void setComentario(Comentario comentario) {
        this.comentario = comentario;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(String idLibro) {
        this.idLibro = idLibro;
    }

    public String getIdComentarioEditar() {
        return idComentarioEditar;
    }

    public void setIdComentarioEditar(String idComentarioEditar) {
        this.idComentarioEditar = idComentarioEditar;
    }

    public void cargarComentarioParaEditar(String idComentario) {
        this.comentario = comentarioDAO.obtenerComentarioPorCodigo(idComentario);
        this.idUsuario = comentario.getUsuario().getNombreUsuario();
        this.idLibro = String.valueOf(comentario.getLibro().getId());
        this.idComentarioEditar = idComentario;
    }

    public String actualizarComentario() {
        try {
            Usuario usuario = usuarioDAO.buscarPorNombreUsuario(idUsuario);
            Integer idLibroInt = parseId(idLibro);
            Libro libro = (idLibroInt != null) ? libroDAO.buscaId(idLibroInt) : null;

            if (usuario != null && libro != null) {
                comentario.setUsuario(usuario);
                comentario.setLibro(libro);
                comentarioDAO.actualizarComentario(comentario);
                comentario = new Comentario();
                idComentarioEditar = null;

                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_INFO, "Comentario actualizado", "Se actualizó correctamente."));

                // Redirige con parámetro
                return "/cliente/visualizaLibro.xhtml?faces-redirect=true&amp;id=" + idLibro;
            } else {
                if (usuario == null) {
                    FacesContext.getCurrentInstance().addMessage("formComentario:idUsuario",
                            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Usuario no encontrado", "No se encontró un usuario con nombre: " + idUsuario));
                }
                if (libro == null) {
                    FacesContext.getCurrentInstance().addMessage("formComentario:idLibro",
                            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Libro no encontrado", "No se encontró un libro con ID: " + idLibro));
                }
            }
        } catch (Exception e) {
            e.printStackTrace(); // Para ver qué pasó
        }

        return null; // Se queda en la misma vista si algo falla
    }



    public void eliminarComentario(String idComentario) {
        comentarioDAO.eliminarComentario(idComentario);
    }


    public Usuario obtenerUsuarioActual() {
        String nombreUsuario = FacesContext.getCurrentInstance().getExternalContext().getRemoteUser();
        if (nombreUsuario != null) {
            return usuarioDAO.buscarPorNombreUsuario(nombreUsuario);
        }
        return null; // O manejar un caso por defecto si no está autenticado
    }

    private Integer parseId(String id) {
        try {
            return Integer.parseInt(id);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

