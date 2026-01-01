package daw.app.model.dao;

import daw.app.model.Libro;
import daw.app.model.Usuario;

import java.util.List;
import java.util.stream.Collectors;

public interface ILibrosDAO {
    Libro buscaId(Integer id);
    List<Libro> buscaTodos();
    void crea(Libro c);
    boolean guarda(Libro c);
    void borra(int codigo);
    List<Libro> buscaPorUsuario(Usuario usuario);

}
