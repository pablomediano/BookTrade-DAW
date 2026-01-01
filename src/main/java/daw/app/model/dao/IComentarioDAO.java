package daw.app.model.dao;

import daw.app.model.Comentario;
import java.util.List;

public interface IComentarioDAO {
    List<Comentario> obtenerComentarios(Integer codLibro);
    void guardarComentario(Comentario comentario);
    void eliminarComentario(String idComentario);
    void actualizarComentario(Comentario comentario);
    Comentario obtenerComentarioPorCodigo(String idComentario);
}
