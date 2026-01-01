package daw.app.model.dao.jpa;

import daw.app.model.Comentario;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.IComentarioDAO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.transaction.Transactional;

import java.util.List;

@DAOJpa
@ApplicationScoped
@Transactional
public class ComentarioDAOJpa implements IComentarioDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Comentario> obtenerComentarios(Integer codigoLibro) {
        return em.createQuery(
                        "SELECT c FROM Comentario c WHERE c.libro.codigoLibro = :codigo",
                        Comentario.class)
                .setParameter("codigo", codigoLibro)
                .getResultList();
    }


    @Override
    public void guardarComentario(Comentario comentario) {
        if (comentario.getIdCom() == null || comentario.getIdCom().isEmpty()) {
            comentario.setIdCom(java.util.UUID.randomUUID().toString().substring(0, 8));
        }
        em.persist(comentario);
    }

    @Override
    public void eliminarComentario(String idComentario) {
        Comentario c = em.find(Comentario.class, idComentario);
        if (c != null) {
            em.remove(c);
        }
    }

    @Override
    public void actualizarComentario(Comentario comentario) {
        em.merge(comentario);
    }

    @Override
    public Comentario obtenerComentarioPorCodigo(String idComentario) {
        return em.find(Comentario.class, idComentario);
    }


}
