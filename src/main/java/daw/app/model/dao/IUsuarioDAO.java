package daw.app.model.dao;

import daw.app.model.Usuario;
import java.util.List;

public interface IUsuarioDAO {
    Usuario buscarPorNombreUsuario(String nombreUsuario);
    List<Usuario> listarTodos();
    void crear(Usuario usuario);
    void borrar(String nombreUsuario);
    void actualizar(Usuario usuario);

}
