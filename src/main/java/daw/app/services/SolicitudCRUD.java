package daw.app.services;

import daw.app.model.Solicitud;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.ISolicitudDAO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class SolicitudCRUD {

    @Inject @DAOJpa
    private ISolicitudDAO solicitudDAO;

    public List<Solicitud> obtenerSolicitudes() {
        return solicitudDAO.obtenerSolicitudes();
    }

    public void guardarSolicitud(Solicitud solicitud) {
        solicitudDAO.guardarSolicitud(solicitud);
    }

    public void eliminarSolicitud(String codigoSolicitud) {
        solicitudDAO.eliminarSolicitud(codigoSolicitud);
    }

    public void actualizarSolicitud(Solicitud solicitud) {
        solicitudDAO.actualizarSolicitud(solicitud);
    }

    public Solicitud obtenerSolicitudPorCodigo(String codigoSolicitud) {
        return solicitudDAO.obtenerSolicitudPorCodigo(codigoSolicitud);
    }
    public List<Solicitud> buscarSolicitudesPorFiltro(String filtro) {
        return solicitudDAO.buscarSolicitudesPorFiltro(filtro);
    }
}
