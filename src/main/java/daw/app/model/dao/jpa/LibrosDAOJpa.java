package daw.app.model.dao.jpa;

import daw.app.model.Libro;
import daw.app.model.Usuario;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.ILibrosDAO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
@DAOJpa
@Transactional
public class LibrosDAOJpa implements ILibrosDAO {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Libro buscaId(Integer id) {
        // Se busca el libro en la BD.
        Libro encontrado = em.find(Libro.class, id);
        // Se retorna una copia (suponiendo que Libro tiene un constructor de copia)
        return (encontrado != null) ? new Libro(encontrado) : null;
    }

    @Override
    public List<Libro> buscaTodos() {
        // Se obtiene la lista completa mediante una consulta JPQL.
        List<Libro> lista = em.createQuery("SELECT l FROM Libro l", Libro.class)
                .getResultList();
        // Se retorna una lista de copias para evitar efectos colaterales.
        return lista.stream().map(Libro::new).collect(Collectors.toList());
    }

    @Override
    public void crea(Libro c) {
        // Se persiste en la BD.
        em.persist(c);
    }

    @Override
    public boolean guarda(Libro c) {
        // Se verifica si existe un libro con ese id.
        if (em.find(Libro.class, c.getId()) != null) {
            // Se crea una copia del libro y se actualiza mediante merge.
            Libro actualizado = new Libro(c);
            em.merge(actualizado);
            return true;
        }
        return false;
    }

    @Override
    public void borra(int codigo) {
        // Borrar comentarios relacionados con el libro
        int comentariosBorrados = em.createQuery(
                        "DELETE FROM Comentario c WHERE c.libro.codigoLibro = :id")
                .setParameter("id", codigo)
                .executeUpdate();
        System.out.println("Comentarios eliminados: " + comentariosBorrados);

        // Borrar solicitudes relacionadas con el libro
        int solicitudesBorradas = em.createQuery(
                        "DELETE FROM Solicitud s WHERE s.libroOfrecido.codigoLibro = :id")
                .setParameter("id", codigo)
                .executeUpdate();
        System.out.println("Solicitudes eliminadas: " + solicitudesBorradas);

        // Buscar y eliminar el libro
        Libro libro = em.find(Libro.class, codigo);
        if (libro != null) {
            System.out.println("Eliminando libro con código: " + codigo);
            em.remove(libro);
        } else {
            System.out.println("No se encontró el libro con código: " + codigo);
        }
    }


    @Override
    public List<Libro> buscaPorUsuario(Usuario usuario) {
        return em.createQuery("SELECT l FROM Libro l WHERE l.usuario = :usuario", Libro.class)
                .setParameter("usuario", usuario)
                .getResultList();
    }
}
