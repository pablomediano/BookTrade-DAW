package daw.app.controller;

import daw.app.model.Usuario;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.IUsuarioDAO;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.logging.Logger;

@Named("ctrlUsuarios")
@ViewScoped
public class UsuarioController implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Inject @DAOJpa
    private IUsuarioDAO usuarioDAO;

    @Inject
    FacesContext fc;

    private Usuario usuario;

    public UsuarioController() {}

    @PostConstruct
    public void init() {
        usuario = new Usuario();
    }

    public List<Usuario> getUsuarios() {
        return usuarioDAO.listarTodos();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String crea() {
        boolean errores = false;

        if (usuario.getNombre() == null || usuario.getNombre().isEmpty()) {
            mostrarMensajeError("nombre", "El nombre es obligatorio.");
            errores = true;
        }
        if (usuario.getApellido1() == null || usuario.getApellido1().isEmpty()) {
            mostrarMensajeError("apellido1", "El apellido 1 es obligatorio.");
            errores = true;
        }
        if (usuario.getSexo() == null || usuario.getSexo().isEmpty()) {
            mostrarMensajeError("sexo", "El sexo es obligatorio.");
            errores = true;
        }
        if (usuario.getEmail() == null || usuario.getEmail().isEmpty()) {
            mostrarMensajeError("email", "El email es obligatorio.");
            errores = true;
        }
        if (usuario.getNombreUsuario() == null || usuario.getNombreUsuario().isEmpty()) {
            mostrarMensajeError("username", "El nombre de usuario es obligatorio.");
            errores = true;
        }
        if (usuario.getContrasena() == null || usuario.getContrasena().isEmpty()) {
            mostrarMensajeError("password", "La contraseña es obligatoria.");
            errores = true;
        }

        if (usuario.getEmail() != null && !usuario.getEmail().isEmpty() &&
                !usuario.getEmail().matches("^[\\w-]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            mostrarMensajeError("email", "Email inválido.");
            errores = true;
        }

        if (usuario.getFechaNacimiento() == null || usuario.getFechaNacimiento().getYear() < 80) {
            mostrarMensajeError("fechaNacimiento", "Fecha de nacimiento inválida.");
            errores = true;
        }

        if (usuario.getNombreUsuario() != null &&
                usuarioDAO.buscarPorNombreUsuario(usuario.getNombreUsuario()) != null) {
            mostrarMensajeError("username", "Nombre de usuario ya existe.");
            errores = true;
        }

        if (errores) {
            return null;
        }

        usuarioDAO.crear(usuario);

        return "confirmedRegister?faces-redirect=true&nombreUsuario=" + usuario.getNombreUsuario();
    }

    public void borra(Usuario usuario) {
        usuarioDAO.borrar(usuario.getNombreUsuario());
    }

    public void editRow() {
        String nombreUsuario = FacesContext.getCurrentInstance()
                .getExternalContext()
                .getRequestParameterMap()
                .get("nombreUsuario");

        if (nombreUsuario != null) {
            this.usuario = usuarioDAO.buscarPorNombreUsuario(nombreUsuario);
        }
    }


    public String actualizaUsuario() {
        usuarioDAO.actualizar(usuario);
        return "users?faces-redirect=true";
    }

    private void mostrarMensajeError(String campoId, String mensaje) {
        fc.addMessage("formRegistro:" + campoId, new FacesMessage(FacesMessage.SEVERITY_ERROR, mensaje, null));
    }

    public String registrar() {
        if (usuario.getNombreUsuario() != null && usuario.getContrasena() != null) {
            // Aquí puedes agregar lógica para guardar en la base de datos.
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Registro exitoso", null));
            return "login?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error en el registro", null));
            return null;
        }
    }
}
