package daw.app.model.dao.jpa;

import daw.app.model.Usuario;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.IUsuarioDAO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;

@DAOJpa
@ApplicationScoped
@Transactional
public class UsuarioDAOJpa implements IUsuarioDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        return em.find(Usuario.class, nombreUsuario);
    }

    @Override
    public List<Usuario> listarTodos() {
        return em.createQuery("SELECT u FROM Usuario u", Usuario.class).getResultList();
    }
    @Override
    public void crear(Usuario usuario) {
        em.persist(usuario);
    }
    @Override
    public void borrar(String nombreUsuario) {
        Usuario u = em.find(Usuario.class, nombreUsuario);
        if (u != null) {
            em.remove(u);
        }
    }

    @Override
    public void actualizar(Usuario usuario) {
        em.merge(usuario); // merge actúa como update
    }

}
