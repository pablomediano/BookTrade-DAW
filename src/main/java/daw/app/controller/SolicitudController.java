package daw.app.controller;

import daw.app.model.Libro;
import daw.app.model.Solicitud;
import daw.app.model.Usuario;
import daw.app.model.dao.ILibrosDAO;
import daw.app.services.SolicitudCRUD;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.IUsuarioDAO;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.SecurityContext;

import java.io.Serializable;
import java.security.Principal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Named("SolicitudCambio")
@SessionScoped
public class SolicitudController implements Serializable {

    private Solicitud solicitud = new Solicitud();

    @Inject
    private daw.app.service.NotificacionService notificacionService;

    @Inject @DAOJpa
    private ILibrosDAO libroDAO;

    @Inject
    private SolicitudController solicitudController;

    @Inject
    private SolicitudCRUD solicitudCRUD;

    @Inject @DAOJpa
    private IUsuarioDAO usuarioDAO;

    @Inject
    private SecurityContext sc;

    @Inject
    private FacesContext fc;

    private Usuario usuarioActual;

    private List<Libro> misLibros;

    private Integer libroSeleccionadoId;
    private Libro libroSeleccionado;
    private String filtro;

    // Getters y setters
    public Solicitud getSolicitud() { return solicitud; }
    public void setSolicitud(Solicitud solicitud) { this.solicitud = solicitud; }

    public String enviarSolicitud() {
        if (!validarSolicitud()) return null;

        // Recuperar el libro seleccionado
        Libro libro = libroDAO.buscaId(libroSeleccionadoId);

        // Crear la solicitud
        solicitud.setLibroOfrecido(libro);
        solicitud.setSolicitudConfirmada(true);
        solicitud.setFechaSolicitud(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()));

        // Guardar la solicitud en la base de datos
        solicitudCRUD.guardarSolicitud(solicitud);
        mostrarMensajeInfo("Solicitud enviada con éxito.");

        // Obtener el nombre del usuario logueado
        String nombreUsuario = solicitud.getUsuario().getNombreUsuario();

        // Crear el mensaje para la notificación
        String mensaje = "El usuario " + nombreUsuario + " ha creado una nueva solicitud para intercambiar el libro \"" + libro.getTitulo() + "\".";

        // Enviar la notificación a todos los usuarios menos al que la ha creado
        notificacionService.enviarMensaje(mensaje, nombreUsuario);

        // Redirigir a la página de confirmación de solicitud
        return "confirmationRequest.xhtml?faces-redirect=true";
    }


    public void eliminarSolicitud(Solicitud oferta) {
        if (oferta != null && oferta.getCodigoSolicitud() != null) {
            solicitudCRUD.eliminarSolicitud(oferta.getCodigoSolicitud());
            mostrarMensajeInfo("Solicitud eliminada con éxito.");
            FacesContext.getCurrentInstance().getPartialViewContext().getRenderIds().add("offersForm");
            FacesContext.getCurrentInstance().getPartialViewContext().getRenderIds().add("tablaSolicitudes");
            FacesContext.getCurrentInstance().getPartialViewContext().getRenderIds().add("mensajeNoOfertas");
        } else {
            mostrarMensajeError("Error: No se pudo eliminar la solicitud.");
        }
    }

    public String actualizarSolicitud() {
        solicitudCRUD.actualizarSolicitud(solicitud);
        mostrarMensajeInfo("Solicitud actualizada con éxito.");
        return "confirmationUpdateRequest.xhtml?faces-redirect=true&codigoSolicitud=" + solicitud.getCodigoSolicitud();
    }

    public void nuevaSolicitud() {
        solicitud = new Solicitud();

        // Asociar usuario automáticamente
        Principal principal = sc.getCallerPrincipal();
        if (principal != null) {
            String nombreUsuario = principal.getName();
            Usuario usuario = usuarioDAO.buscarPorNombreUsuario(nombreUsuario);
            if (usuario != null) {
                solicitud.setUsuario(usuario); // Asignar usuario logueado
            }
        }
    }

    public void seleccionarSolicitud(Solicitud solicitudSeleccionada) {
        if (solicitudSeleccionada != null) {
            this.solicitud = solicitudSeleccionada;
        }
    }

    public void cargarSolicitudDesdeURL() {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        Map<String, String> params = facesContext.getExternalContext().getRequestParameterMap();
        String codigoSolicitud = params.get("codigoSolicitud");

        if (codigoSolicitud != null && !codigoSolicitud.isEmpty()) {
            this.solicitud = solicitudCRUD.obtenerSolicitudPorCodigo(codigoSolicitud);
        }
    }

    private boolean validarSolicitud() {
        if (solicitud.getUsuario() == null) {
            mostrarMensajeError("Error: No se detectó ningún usuario logueado.");
            return false;
        }
        if (libroSeleccionadoId == null) {
            mostrarMensajeError("Error: Debes seleccionar un libro que ofreces.");
            return false;
        }

        if (solicitud.getLibroDeseado() == null || solicitud.getLibroDeseado().trim().isEmpty()) {
            mostrarMensajeError("Error: Debes ingresar el libro que deseas.");
            return false;
        }
        return true;
    }

    private void mostrarMensajeError(String mensaje) {
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, mensaje, null));
    }

    private void mostrarMensajeInfo(String mensaje) {
        fc.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, mensaje, null));
    }

    @PostConstruct
    public void init() {
        Principal principal = sc.getCallerPrincipal();
        if (principal != null) {
            String nombreUsuario = principal.getName();
            this.usuarioActual = usuarioDAO.buscarPorNombreUsuario(nombreUsuario);
        }
    }
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public List<Libro> getMisLibros() {
        if (usuarioActual == null) return List.of(); // Evita null
        return libroDAO.buscaPorUsuario(usuarioActual);
    }
    public void actualizaLibroSeleccionado() {
        if (libroSeleccionadoId != null) {
            libroSeleccionado = libroDAO.buscaId(libroSeleccionadoId);
            solicitud.setLibroOfrecido(libroSeleccionado); // actualiza en la solicitud también
        }
    }

    public Integer getLibroSeleccionadoId() { return libroSeleccionadoId; }
    public void setLibroSeleccionadoId(Integer id) { this.libroSeleccionadoId = id; }
    public Libro getLibroSeleccionado() { return libroSeleccionado; }

    public String getFiltro() {
        return filtro;
    }

    public void setFiltro(String filtro) {
        this.filtro = filtro;
    }
    public void resetFiltro() {
        filtro = "";
    }

    public List<Solicitud> getListaOfertas() {
        List<Solicitud> todos = solicitudCRUD.obtenerSolicitudes();

        if (filtro == null || filtro.trim().isEmpty()) {
            return todos; // Si no hay filtro, devuelve todas las solicitudes
        }

        String f = filtro.trim().toLowerCase(); // Convierte el filtro a minúsculas

        // Filtra las solicitudes según el filtro
        return todos.stream()
                .filter(s -> s.getLibroOfrecido().getTitulo().toLowerCase().contains(f)   // Filtra por título del libro ofrecido
                        || s.getLibroDeseado().toLowerCase().contains(f)                  // Filtra por libro deseado
                        || (s.getComentarios() != null && s.getComentarios().toLowerCase().contains(f))  // Filtra por comentarios
                        || s.getUsuario().getNombreUsuario().toLowerCase().contains(f))   // Filtra por nombre de usuario
                .collect(Collectors.toList());
    }


}
