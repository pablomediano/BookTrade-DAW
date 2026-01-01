package daw.app.model.dao.jpa;

import daw.app.model.Solicitud;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.ISolicitudDAO;
import jakarta.enterprise.context.ApplicationScoped;
// import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

@DAOJpa
@ApplicationScoped
@Transactional
public class SolicitudDAOJpa implements ISolicitudDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Solicitud> obtenerSolicitudes() {
        return em.createQuery("SELECT s FROM Solicitud s", Solicitud.class).getResultList();
    }

    @Override
    public void guardarSolicitud(Solicitud solicitud) {
        if (solicitud.getCodigoSolicitud() == null || solicitud.getCodigoSolicitud().isEmpty()) {
            solicitud.setCodigoSolicitud(UUID.randomUUID().toString().substring(0, 8));
        }
        em.persist(solicitud);
    }

    @Override
    public void eliminarSolicitud(String codigoSolicitud) {
        Solicitud s = em.find(Solicitud.class, codigoSolicitud);
        if (s != null) {
            em.remove(s);
        }
    }

    @Override
    public void actualizarSolicitud(Solicitud solicitud) {
        em.merge(solicitud);
    }

    @Override
    public Solicitud obtenerSolicitudPorCodigo(String codigoSolicitud) {
        return em.find(Solicitud.class, codigoSolicitud);
    }

    @Override
    public List<Solicitud> buscarSolicitudesPorFiltro(String filtro) {
        String query = "SELECT s FROM Solicitud s WHERE s.libroOfrecido.titulo LIKE :filtro OR s.libroDeseado LIKE :filtro";
        return em.createQuery(query, Solicitud.class)
                .setParameter("filtro", "%" + filtro + "%")
                .getResultList();
    }

}
