package daw.app;

import daw.app.model.Libro;
import daw.app.model.Solicitud;
import daw.app.model.Comentario;
import daw.app.model.dao.IComentarioDAO;
import daw.app.model.Usuario;
import daw.app.model.dao.DAOJpa;
import daw.app.model.dao.ILibrosDAO;
import daw.app.model.dao.ISolicitudDAO;
import daw.app.model.dao.IUsuarioDAO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.Startup;
import jakarta.enterprise.inject.Default;
import jakarta.faces.annotation.FacesConfig;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.authentication.mechanism.http.BasicAuthenticationMechanismDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.FormAuthenticationMechanismDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.LoginToContinue;
import org.glassfish.soteria.identitystores.annotation.Credentials;
import org.glassfish.soteria.identitystores.annotation.EmbeddedIdentityStoreDefinition;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import java.util.logging.Logger;

import static java.util.logging.Logger.getLogger;

@EmbeddedIdentityStoreDefinition({
        @Credentials(callerName = "admin",   password = "secret1",    groups = {"ADMINISTRADORES"}),
        @Credentials(callerName = "user",    password = "secret2",    groups = {"USUARIOS"}),
        @Credentials(callerName = "juanpg",  password = "password123",groups = {"USUARIOS"}),
        @Credentials(callerName = "marialm", password = "password456",groups = {"USUARIOS"}),
        @Credentials(callerName = "carlosgs",password = "password789",groups = {"USUARIOS"}),
        @Credentials(callerName = "laurajm", password = "pwd101112",  groups = {"USUARIOS"}),
        @Credentials(callerName = "pedrorv", password = "pass131415", groups = {"USUARIOS"})
})
@FormAuthenticationMechanismDefinition(
        loginToContinue = @LoginToContinue(
                loginPage = "/login.xhtml",
                errorPage = "/login.xhtml?error",
                useForwardToLogin = false
        )
)
@BasicAuthenticationMechanismDefinition(realmName = "Booktrade")
@FacesConfig
@Named("app")
@Default
@ApplicationScoped
public class AppConfig {

    @Inject @DAOJpa
    private ILibrosDAO librosDAO;

    @Inject @DAOJpa
    private ISolicitudDAO solicitudDAO;

    @Inject @DAOJpa
    private IComentarioDAO comentarioDAO;

    @Inject @DAOJpa
    private IUsuarioDAO usuarioDAO;

    private final Logger log = getLogger(AppConfig.class.getName());

    public AppConfig() {
        log.info(">>> Application starting...");
    }

    public void onStartup(@Observes Startup event) {
        log.info("Creando datos de prueba");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            // --- Usuarios ---
            Date f1 = sdf.parse("1990-05-15");
            Usuario u1 = new Usuario("Juan","Pérez","Gómez","Masculino",
                    "juan.perez@example.com",f1,
                    "juanpg","password123");
            Date f2 = sdf.parse("1985-08-22");
            Usuario u2 = new Usuario("María","López","Martínez","Femenino",
                    "maria.lopez@example.com",f2,
                    "marialm","password456");
            Date f3 = sdf.parse("1995-11-30");
            Usuario u3 = new Usuario("Carlos","García","Sánchez","Masculino",
                    "carlos.garcia@example.com",f3,
                    "carlosgs","password789");
            Usuario admin = new Usuario("admin",null,null,null,null,null,
                    "admin","secret1");
            Usuario user  = new Usuario("user", null,null,null,null,null,
                    "user","secret2");
            Date f4 = sdf.parse("1992-02-10");
            Usuario u4 = new Usuario("Laura","Jiménez","Morales","Femenino",
                    "laura.jimenez@example.com",f4,
                    "laurajm","pwd101112");
            Date f5 = sdf.parse("1988-07-05");
            Usuario u5 = new Usuario("Pedro","Rivera","Vega","Masculino",
                    "pedro.rivera@example.com",f5,
                    "pedrorv","pass131415");

            usuarioDAO.crear(u1);
            usuarioDAO.crear(u2);
            usuarioDAO.crear(u3);
            usuarioDAO.crear(admin);
            usuarioDAO.crear(user);
            usuarioDAO.crear(u4);
            usuarioDAO.crear(u5);

            // --- Libros ---
            Libro[] libros = new Libro[] {
                    new Libro("El Principito","Antoine de Saint-Exupéry","Clásico infantil.",u1,0,"Usado - Buen estado"),
                    new Libro("Cien años de soledad","Gabriel García Márquez","Realismo mágico.",u2,0,"Usado - Buen estado"),
                    new Libro("1984","George Orwell","Distopía totalitaria.",u3,0,"Usado - Aceptable"),
                    new Libro("Don Quijote de la Mancha","Miguel de Cervantes","Novela clásica española.",u2,0,"Usado - Excelente"),
                    new Libro("La sombra del viento","Carlos Ruiz Zafón","Misterio en Barcelona.",u1,0,"Nuevo"),
                    new Libro("Fahrenheit 451","Ray Bradbury","Censura de libros.",u3,0,"Usado - Buen estado"),
                    new Libro("El Hobbit","J.R.R. Tolkien","Aventura en la Tierra Media.",u4,0,"Usado - Como nuevo"),
                    new Libro("Crónica de una muerte anunciada","Gabriel García Márquez","Asesinato inevitable.",u2,0,"Usado - Aceptable"),
                    new Libro("El código Da Vinci","Dan Brown","Thriller y conspiraciones.",admin,0,"Nuevo"),
                    new Libro("Orgullo y prejuicio","Jane Austen","Romance clásico.",user,0,"Usado - Buen estado"),
                    new Libro("Matar a un ruiseñor","Harper Lee","Injusticia racial.",u5,0,"Nuevo"),
                    new Libro("El gran Gatsby","F. Scott Fitzgerald","Sueño americano.",u1,0,"Usado - Buen estado"),
                    new Libro("Hamlet","William Shakespeare","Tragedia de venganza.",u2,0,"Usado - Aceptable"),
                    new Libro("La Iliada","Homero","Guerra de Troya.",u3,0,"Usado - Bueno"),
                    new Libro("Donde los árboles cantan","Laura Gallego","Fantasía juvenil.",u4,0,"Nuevo"),
                    new Libro("El psicoanalista","John Katzenbach","Thriller psicológico.",u5,0,"Usado - Buen estado"),
                    new Libro("Siddhartha","Hermann Hesse","Búsqueda espiritual.",user,0,"Usado - Aceptable"),
                    new Libro("El nombre de la rosa","Umberto Eco","Misterio medieval.",admin,0,"Nuevo"),
                    new Libro("Moby Dick","Herman Melville","Obsesión y venganza.",u1,0,"Usado - Bueno"),
                    new Libro("Cumbres borrascosas","Emily Brontë","Amor y venganza.",u2,0,"Usado - Buen estado"),
                    new Libro("El Principito","Antoine de Saint-Exupéry","Clásico infantil.",u2,0,"Usado - Buen estado"),
                    new Libro("1984","George Orwell","Distopía totalitaria.",u1,0,"Usado - Aceptable"),
                    new Libro("La sombra del viento","Carlos Ruiz Zafón","Misterio en Barcelona.",u3,0,"Nuevo")
            };
            for (Libro l : libros) {
                librosDAO.crea(l);
            }

            // --- Solicitudes de ejemplo ---
            Solicitud sol1 = new Solicitud();
            sol1.setCodigoSolicitud(UUID.randomUUID().toString().substring(0,8));
            sol1.setUsuario(u1);
            sol1.setLibroOfrecido(libros[0]);
            sol1.setLibroDeseado("1984");
            sol1.setComentarios("Interesado en intercambiar por 1984.");
            sol1.setFechaSolicitud("2025-03-31 12:00:00");
            sol1.setSolicitudConfirmada(true);
            solicitudDAO.guardarSolicitud(sol1);

            Solicitud sol2 = new Solicitud();
            sol2.setCodigoSolicitud(UUID.randomUUID().toString().substring(0,8));
            sol2.setUsuario(u2);
            sol2.setLibroOfrecido(libros[1]);
            sol2.setLibroDeseado("El Principito");
            sol2.setComentarios("Busco un ejemplar en mejor estado.");
            sol2.setFechaSolicitud("2025-04-01 14:00:00");
            sol2.setSolicitudConfirmada(false);
            solicitudDAO.guardarSolicitud(sol2);

            Solicitud sol3 = new Solicitud();
            sol3.setCodigoSolicitud(UUID.randomUUID().toString().substring(0,8));
            sol3.setUsuario(u3);
            sol3.setLibroOfrecido(libros[2]);
            sol3.setLibroDeseado("Cien años de soledad");
            sol3.setComentarios("Interesado en un intercambio justo.");
            sol3.setFechaSolicitud("2025-04-02 09:30:00");
            sol3.setSolicitudConfirmada(true);
            solicitudDAO.guardarSolicitud(sol3);

            Solicitud sol4 = new Solicitud();
            sol4.setCodigoSolicitud(UUID.randomUUID().toString().substring(0,8));
            sol4.setUsuario(u1);
            sol4.setLibroOfrecido(libros[0]);
            sol4.setLibroDeseado("La sombra del viento");
            sol4.setComentarios("Tengo mucho interés en este libro.");
            sol4.setFechaSolicitud("2025-04-03 16:45:00");
            sol4.setSolicitudConfirmada(true);
            solicitudDAO.guardarSolicitud(sol4);

            // Comentarios
            Comentario[] comentarios = new Comentario[] {
                    createComment("Me encantó este libro.", libros[0], u1),
                    createComment("Denso pero interesante.", libros[1], u2),
                    createComment("Estado regular.", libros[2], u3),
                    createComment("Trama adictiva.", libros[4], u4),
                    createComment("Personajes fantásticos.", libros[5], u1),
                    createComment("Final predecible.", libros[6], u2),
                    createComment("Ambientación excelente.", libros[8], admin),
                    createComment("Reflexión social.", libros[10], u5),
                    createComment("Estilo magistral.", libros[11], u3),
                    createComment("Complejo pero valió.", libros[12], u2),
                    createComment("Aventura inolvidable.", libros[14], u1)
            };
            for (Comentario c : comentarios) {
                comentarioDAO.guardarComentario(c);
            }

            log.info("Datos de prueba cargados correctamente.");

        } catch (ParseException e) {
            log.severe("Error al parsear fechas: " + e.getMessage());
        }
    }

    private Comentario createComment(String texto, Libro libro, Usuario usuario) {
        Comentario c = new Comentario();
        c.setTexto(texto);
        c.setLibro(libro);
        c.setUsuario(usuario);
        c.setPuntuacion((int)(Math.random()*5)+1);
        return c;
    }
}