package daw.app.services;

import daw.app.model.Usuario;
import java.util.List;

public interface UsuarioCRUD {
    void crea(Usuario usuario);
    void guarda(Usuario usuario);
    void borra(String nombreUsuario);
    void actualiza(Usuario usuario);
    Usuario buscaNombreUsuario(String nombreUsuario);
    List<Usuario> buscaTodos();
}