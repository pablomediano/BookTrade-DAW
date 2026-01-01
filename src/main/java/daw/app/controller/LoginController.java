package daw.app.controller;

import daw.app.model.Usuario;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.IUsuarioDAO;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.io.Serializable;

@Named("loginController")
@SessionScoped
public class LoginController implements Serializable {
    @Inject
    HttpServletRequest request;

    public String logout() throws ServletException {
        request.logout();
        request.getSession().invalidate();
        return "/home.xhtml?faces-redirect=true"; //PRG
    }
}

