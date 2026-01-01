package daw.app.model.dao;

import daw.app.model.Solicitud;
import java.util.List;

public interface ISolicitudDAO {
    List<Solicitud> obtenerSolicitudes();
    void guardarSolicitud(Solicitud solicitud);
    void eliminarSolicitud(String codigoSolicitud);
    void actualizarSolicitud(Solicitud solicitud);
    Solicitud obtenerSolicitudPorCodigo(String codigoSolicitud);
    List<Solicitud> buscarSolicitudesPorFiltro(String filtro);
}
