# Changelog

## Iteración Inicial - 2025-02-21

### Added

- Página de inicio ``home.html`` (Pablo Mediano)
- Página de inicio de sesión ``login.html`` (Pablo Mediano)
- Carpeta de imágenes ``imagenes`` (Pablo Mediano)
- Página de registro ``register.html`` (Mario Martínez)
- Página de intercambio de libros ``exchange.html`` (Maria Lucia Gomez)

## Primera Iteración - 2025-03-02

### Added

- Vista JSF ``exchange.xhtml`` (Mario Martínez)
- Vista JSF ``register.xhtml`` (Mario Martínez)
- Vista JSF ``login.xhtml`` (Mario Martínez)
- Vista JSF ``home.xhtml`` (Mario Martínez)
- Vista JSF ``exchangeRequest.xhtml`` (Pablo Mediano)
- Vista JSF ``confirmationRequest.xhtml`` (Pablo Mediano)
- Vista JSF ``offers.xhtml`` (Pablo Mediano)
- Clase ``Solicitud.java`` (Pablo Mediano)
- Añadido Managed Bean en ``Solicitud.java`` para gestionar solicitudes de intercambio. (Pablo Mediano)
- Añadido sideBar faltante en vista jsf ``offers.xhtml`` (Mario Martínez)
- Añadido Servlet con arquitectura MVC clasica ``registerservlet.java`` (Maria Lucia Gomez)
- Vista JSF ``confirmedRegister.xhtml`` (Maria Lucia Gomez)
- Clase ``Usuario.java`` (Maria Lucia Gomez)
- Clase ``Comentario.java`` (Maria Lucia Gomez)
- Clase ``Libro.java`` (Mario Martínez)

### Fixed

- Arreglo de encabezado en ``exchange.html`` para ``exchange.xthml`` (Pablo Mediano)
- Arreglo de encabezado en ``register.html`` para ``register.xhtml`` (Pablo Mediano)
- Arreglo de diseño general a la plantilla ``index.xhtml`` para que cuando se pulse el botón "Book Trade" de arriba a la izquierda te lleve a la página de inicio (Pablo Mediano)

### Changed

- Diseño del botón "Solicitar libros" por "Solicitar intercambio" en ``exchange.html`` para ``exchange.xhtml``(Pablo Mediano)

### Removed

- Botón "Obtener libros" en ``exchange.xhtml`` (Pablo Mediano)
- Eliminado ``helloservlet.java`` (Pablo Mediano)

## Segunda Iteración - 2025-03-21

### Added

- Plantilla CSS ``styles.css`` (Maria Lucia Gómez)
- Plantilla CSS ``error-styles.css`` (Maria Lucia Gómez)
- Plantilla XHTML ``error-template.xhtml`` (Maria Lucia Gómez)
- Vista JSF para errores ``404.xhtml`` (Maria Lucia Gómez)
- Vista JSF para errores ``403.xhtml`` (Maria Lucia Gómez)
- Vista JSF para errores ``500.xhtml`` (Maria Lucia Gómez)
- Modulo en ``web.xml`` para mostrar errores personalizados (Maria Lucia Gomez)
- Managed Bean ``solicitudController.java`` para manejar el bean ``Solicitud`` (Pablo Mediano)
- Manejador de acceso a datos ``solicitudDAO.java`` para guardar las solicitudes (próximamente conectado a la BBDD) (Pablo Mediano)
- Añadido validación de formulario y mensajes de error en ``exchangeRequest.xhtml`` (Pablo Mediano)
- Añadido botón para consultar ofertas de intercambio en ``exchangeRequest.xthml`` (Pablo Mediano)
- Añadido botón para eliminar solicitudes de intercambio en ``offers.xthml`` (Pablo Mediano)
- Vista JSF ``updateRequest.xhtml`` para editar una solicitud ya creada (Pablo Mediano)
- Vista JSF ``confirmationUpdateRequest`` para confirmar que la solicitud se ha editado con éxito (Pablo Mediano)
- Añadido botón para editar solicitudes de intercambio en ``offers.xthml`` (Pablo Mediano)
- Añadido botón para crear una oferta de intercambio en ``offers.xthml`` para cuando no haya ninguna oferta disponible (Pablo Mediano)
- Vista JSF ``updateUser.xhtml`` para editar los datos de un usuario ya creado(Maria Lucia Gomez)
- Vista JSF ``user.xhtml`` para mostrar la gestion completa de los usuarios desde el sidebar (Maria Lucia Gomez)
- Vista JSF ``userData.xhtml`` para mostrar los datos de un usuario especifico ya creado (Maria Lucia Gomez)
- Vista JSF ``users.xhtml`` para mostrar una lista con todos los usuarios creados (Maria Lucia Gomez)
- Manejador de acceso a datos ``UsuarioDAO.java`` para guardar los usuarios
- Interfaz ``UsuarioCRUD`` para crear los metodos CRUD que se implementan en ``UsuarioDAO.java`` (Maria Lucia Gomez)
- Controlador para la gestion de usuarios ``UsuarioController.java`` (Maria Lucia Gomez)
- Vista JSF ``editaLibro.xhtml`` para editar un libro registrado (Mario Martínez Gallego)
- Vista JSF ``listadoLibros.xhtml`` para mostrar una lista con todos los libros registrados (Mario Martínez Gallego)
- Vista JSF ``libro.xhtml`` para mostrar los botones de registrar un libro y mostrar la lista de libros (Mario Martínez Gallego)
- Vista JSF ``visualizaLibro.xhtml`` para mostrar los datos de un libro registrado (Mario Martínez Gallego)
- Managed Bean ``LibroController.java`` para manejar el bean ``Libro`` (Mario Martínez Gallego)
- Manejador de acceso a datos ``libroDAO.java`` para guardar los libros (próximamente conectado a la BBDD) (Mario Martínez Gallego)

### Fixed

- Arreglo sobre archivo ``index.xhtml``  para cumplir formato JSF y asegurar un buen funcionamiento en Jakarta Faces. (Maria Lucia Gómez)
- Arreglo en el bean ``Solicitud.java`` separando el Managed Bean de el Bean (Pablo Mediano)
- Arreglo, no se mostraba "Registrar libro" en el sidebar de ``confirmationRequest.xhtml`` (Pablo Mediano)

### Changed

- Implementación directa de formato CSS en plantilla xhtml ``index.xhtml``, sustituido por el uso de una plantilla CSS ``styles.css`` externa al archivo. (Maria Lucia Gómez)
- Modificado ``exchangeRequest.xhtml`` para que funcione con el nuevo ManagedBean (Pablo Mediano)
- Modificado ``confirmationRequest.xhtml`` para que funcione con el nuevo ManagedBean (Pablo Mediano)
- Modificado ``offers.xhtml`` para que funcione con el nuevo ManagedBean (Pablo Mediano)
- Modificado el orden de los apartados en la sidebar de ``TODOS los archivos .xthml`` (Pablo Mediano)
- Modificado el emoji del apartado "Intercambio de libros" de ``TODOS los archivos .xthml`` (Pablo Mediano)
- Modificada ``Usuario.java`` para permitir acceso y modificacion a sus atributos (Maria Lucia Gomez)
- Modificado ``registerservlet.java`` para evitar su uso en formularios (Maria Lucia Gomez)
- Reemplazada la pagina a la que conducía el apartado "Registrarse" en el sidebar por ``user.xhtml`` en ``TODOS los archivos .xhtml`` (Maria Lucia Gomez)
- Renombrada la vista ``libro.xhtml`` en ``registrarLibro.xhtml``

### Removed

- Eliminado ``AppConfig.java`` (Maria Lucia Gómez)
- Eliminado ``home.xhtml`` (Maria Lucia Gómez)
- Eliminado ``jsptemplate.jsp`` (Maria Lucia Gómez)
- Eliminado ``layout.xhtml`` (Maria Lucia Gómez)

## Tercera Iteración - 2025-04-04

### Added

- Implementación completa de la entidad `Solicitud` como entidad JPA (`Solicitud.java`) con anotación `@Entity` y campo `@Id`. (Pablo Mediano)
- DAO JPA (`SolicitudDAOJpa.java`) que permite guardar, eliminar, actualizar y buscar solicitudes en base de datos mediante `EntityManager`. (Pablo Mediano)
- Interfaz `ISolicitudDAO.java` para desacoplar la lógica de persistencia y permitir múltiples implementaciones. (Pablo Mediano)
- Qualifier personalizado `DAOJpa.java` para diferenciar la implementación JPA dentro de CDI. (Pablo Mediano)
- Configuración del DataSource H2 en `web.xml` con el nombre `java:global/jdbc/booktrade`. (Pablo Mediano)
- Archivo de configuración de JPA `persistence.xml` con la unidad de persistencia `booktradePU` y opción `drop-and-create`. (Pablo Mediano)
- Conexión establecida y verificada a la base de datos H2 (`booktrade.mv.db`) desde IntelliJ. (Pablo Mediano)
- Inserción de datos de prueba (`Solicitud`) desde `AppConfig.java` al iniciar la aplicación. (Pablo Mediano)
- Implementación completa de la entidad `Usuario` como entidad JPA (`Usuario.java`) con anotación `@Entity` y campo `@Id` en `nombreUsuario`. (Pablo Mediano)
- DAO JPA (`UsuarioDAOJpa.java`) que permite guardar, actualizar, eliminar y buscar usuarios en base de datos mediante `EntityManager`. (Pablo Mediano)
- Interfaz `IUsuarioDAO.java` para desacoplar la lógica de acceso a datos y permitir múltiples implementaciones. (Pablo Mediano)
- Qualifier personalizado `DAOJpa.java` utilizado para seleccionar la implementación JPA en CDI. (Pablo Mediano)
- Adaptación del controlador `UsuarioController.java` para trabajar con `IUsuarioDAO` mediante `@Inject @DAOJpa`, utilizando métodos JPA. (Pablo Mediano)
- Formulario de registro de usuarios (`user.xhtml`) conectado a JSF con validaciones completas y estilos Bootstrap. (Pablo Mediano)
- Controlador `LoginController.java` con autenticación básica, gestión de sesión y cierre de sesión. (Pablo Mediano)
- Vista `login.xhtml` funcional conectada a `LoginController` usando `h:form`, `h:inputText` y `h:commandButton`. (Pablo Mediano)
- Inserción de usuarios de prueba en base de datos H2 desde `AppConfig.java` usando `usuarioDAO.guardar(...)`. (Pablo Mediano)
- Implementación completa de la entidad `Libro` como entidad JPA (`Libro.java`) con anotación `@Entity` y campo `@Id`. (Mario Martínez Gallego)
- DAO JPA (`LibrosDAOJpa.java`) que permite guardar, eliminar, actualizar y buscar solicitudes en base de datos mediante `EntityManager`. (Mario Martínez Gallego)
- Interfaz `ILibrosDAO.java` para desacoplar la lógica de persistencia y permitir múltiples implementaciones. (Mario Martínez Gallego)
- Configuración para el control de recursos en la aplicación web JEE añadida a ``web.xml`` (Mario Martínez Gallego)
- Configuración de autenticación básica añadida a ``pom.xml`` (Mario Martínez Gallego)
- @EmbeddedIdentityStoreDefinition añadido a ``AppConfig.java`` para usuarios por defecto (Mario Martínez Gallego)
- @BasicAuthenticationMechanismDefinition añadido a ``AppConfig.java`` para relacionarlo con ``web.xml``(Mario Martínez Gallego)
- @FormAuthenticationMechanismDefinition añadido a ``AppConfig.java`` (Mario Martínez Gallego)
- Añadido botón de cerrar sesión (logout), junto con el nombre del usuario que está conectado, en el footer de la plantilla ``index.xhtml``(Mario Martínez Gallego)
- Añadida interfaz ``IComentarioDAO`` (Maria Lucia Gomez)
- Añadido clase JPA ``ComentarioDAOJpa`` (Maria Lucia Gomez)
- Añadido Controlador para comentario ``ComentarioController.java`` (Maria Lucia Gomez)
- Añadidos datos de insercion de prueba en ``AppConfig.java`` sobre la clase Comentario (Maria Lucia Gomez)

### Changed

- Refactorización de `SolicitudCRUD.java` para usar `ISolicitudDAO` en lugar de una clase concreta (`SolicitudDAO`). (Pablo Mediano)
- Actualización del archivo `AppConfig.java` para incluir la inyección del DAO JPA de `Solicitud`. (Pablo Mediano)
- Refactorización del `UsuarioController.java` para utilizar la interfaz `IUsuarioDAO` en lugar de `UsuarioCRUD`. (Pablo Mediano)
- Adaptación de la vista de `login.xhtml` para utilizar componentes JSF como `h:form`, `h:inputText`, y `h:commandButton`. (Pablo Mediano)
- Eliminación de formularios HTML no vinculados a JSF en el login. (Pablo Mediano)
- Usuarios de los libros por defecto de ``AppConfig.java`` puestos a null (Mario Martínez Gallego)
- Cambiado el formulario en ``login.xhtml`` para usar url específica del propio servidor: j_security_check (Mario Martínez Gallego)
- Eliminado todo el contenido de ``LoginController`` para añadir nuevo logout() y atributo HttpServletRequest en dicha clase (Mario Martínez Gallego)
- Actualizacion de la clase ``Comentario.java`` para su conversión en un entidad para BBDD (Maria Lucia Gomez)

### Fixed

- Error `WELD-001303` al usar `@RequestScoped` en `SolicitudDAOJpa.java` durante el arranque → resuelto temporalmente usando `@ApplicationScoped` durante pruebas. (Pablo Mediano)
- Falta de inicialización del `EntityManager` al inicio → corregido mediante inserción de solicitud de prueba en `AppConfig.java`. (Pablo Mediano)

### Removed

- Comentarios innecesarios en archivos como `SolicitudDAO.java` que ya no se utilizan en la implementación con JPA. (Pablo Mediano)
- Referencias a la implementación antigua `UsuarioCRUD` y su lógica. (Pablo Mediano)
- Formularios HTML no conectados a JSF para el login. (Pablo Mediano)
- `SolicitudDAO.java` Ya que se ha reemplazado por `SolicitudDAOJpa.java` (Pablo Mediano)
- ``registerservlet.java`` ya que ya no se utiliza (Pablo Mediano)
- ``LibrosDAO.java`` Ya que se ha reemplazado por ``LibrosDAOJpa`` (Mario Martínez Gallego)

## Cuarta Iteración - 2025-04-25

### Added

- Vista ``registraComentario.xhtml`` (Mario Martinez)
- Vista `comentarios.xhtml` (Maria Lucía Gomez)
- Identity Store `UsuarioIdentityStore.java` (Maria Lucia Gomez)
- Implementación del sistema de autenticación y autorización utilizando Jakarta Security (Soteria) (Pablo Mediano).
- Carga automática de datos de prueba (usuarios, libros, solicitudes y comentarios) al iniciar la aplicación en `AppConfig.java` (Pablo Mediano).
- Formulario de registro de usuario con validaciones JSF y redirección a la página de confirmación (Pablo Mediano).
- Creación de libros asociados al usuario autenticado (Pablo Mediano).
- Creación de solicitudes de intercambio, con selección de libro ofrecido y visualización de su estado (Pablo Mediano).
- Restricciones de edición y eliminación de solicitudes: solo el propietario de una solicitud puede editarla o eliminarla (Pablo Mediano).
- Controladores JSF (`SolicitudCambio`, `ctrlLibros`, `ctrlUsuarios`) correctamente estructurados (Pablo Mediano).
- Relación correcta entre las entidades (`Libro`, `Usuario`, `Solicitud`) (Pablo Mediano).
- Restricciones de edición y eliminación de libros: solo el propietario de un libro y el administrador pueden editarla o eliminarlo (Mario Martínez).
- Vista `editaComentario.xhtml` (Maria Lucia Gomez).
- Implementada la **barra de búsqueda** para las solicitudes de intercambio en la vista de ofertas de intercambio (`ofertas.xhtml`). (Pablo Mediano)
- Funcionalidad para filtrar las **solicitudes** por: (Pablo Mediano)
    - Título del libro ofrecido
    - Libro deseado
    - Comentarios
    - Nombre del usuario
- Implementada la opción para **mostrar todas las solicitudes** al resetear el filtro. (Pablo Mediano)

### Changed

- ``register.xhtml`` de la carpeta cliente modificado para que funcione como el registro principal (Mario Martínez)
- Cambios en datos de inserción de prueba de comentarios para conexion completa con las clases en `AppConfig.java` (Maria Lucia Gomez)
- Cambios en el diseño de `ComentarioController.java` para persistencia de usuarios y libros en los comenatarios (Maria Lucia Gomez)
- Añadida barra de búsqueda y botón a la vista ``listadoLibros.xhtml`` (Mario Martínez)
- Añadidos más usuarios, libros y comentarios por defecto a ``AppConfig.java`` (Mario Martínez)
- Cambiado el formato de la lista de libros para que salgan mejor ``listadoLibros.xhtml`` (Mario Martínez)
- El campo `libroOfrecido` en `Solicitud` ha sido cambiado de tipo `String` a tipo `Libro` para mejorar la relación entre entidades (Pablo Mediano).
- Se eliminó el atributo `email` de la clase `Solicitud` y sus referencias en todas las vistas y controladores (Pablo Mediano).
- En la vista de solicitudes (`exchangeRequest.xhtml` y `updateRequest.xhtml`), el formulario para seleccionar un libro ofrecido ahora usa un `selectOneMenu` con `Libro.id` (Pablo Mediano).
- Se unificaron dos versiones del archivo `AppConfig` para evitar conflictos de definición de beans (Pablo Mediano).
- Se eliminó la vista `register.xhtml` de la navegación de usuario, siendo reemplazada por el registro de usuarios en `confirmedRegister.xhtml` (Pablo Mediano).
- Cambios en el controlador `UsuarioController` para gestionar correctamente la validación y el registro de usuarios (Pablo Mediano).
- Método borra de la clase ``LibrosDAOJpa`` para hacer borrado en cascada con los comentarios y las solicitudes (Mario Martínez)
- Cambios en `ComentarioController.java` y `VisualizaLibro.html` para gestion de operaciones CRUD en `Comentario`, restringidas segun autentificación como usuario o admin (Maria Lucia Gomez)
- **SolicitudController**: (Pablo Mediano)
    - Modificado el método `getListaOfertas()` para aplicar un filtro dinámico que no distingue entre mayúsculas y minúsculas en los campos `libroOfrecido.titulo`, `libroDeseado`, `comentarios` y `usuario.nombreUsuario`.
    - Añadido el método `resetFiltro()` para resetear el filtro de búsqueda.

- **Vista JSF (`ofertas.xhtml`)**: (Pablo Mediano)
    - Añadida la **barra de búsqueda** con un campo de texto (`h:inputText`) y un botón para mostrar todas las solicitudes.
    - Añadida la funcionalidad de búsqueda por `libroOfrecido.titulo`, `libroDeseado`, `comentarios`, y `usuario.nombreUsuario`.
    - La barra de búsqueda actualiza las solicitudes a través de AJAX en tiempo real (eventos `keyup`).
    - Añadido un botón "Mostrar todos" que resetea el filtro y muestra todas las solicitudes.


### Fixed

* Error 404 al iniciar sesion con usuarios registrados mediante formulario, realizando pequeños cambios en `ComentearioController.java`, `confirmedRegister.xhtml` y `login.xhtml` (Maria Lucia Gomez)
Se corrigió la lógica de búsqueda en el controlador para que busque sin importar las mayúsculas o minúsculas.
### Removed

* `confirmedRegister.xhtml` eliminado de la carpeta cliente para evitar fallos de rutas (Maria Lucia Gomez)
* ``comentarioForm.xhtml`` eliminado ya que hay otra vista para el formulario del comentario (Mario Martínez)
* `register.xhtml` eliminada de la carpeta cliente tras el cambio de flujo de registro de usuarios (Pablo Mediano).
* El campo `email` ha sido completamente eliminado de la clase `Solicitud` y sus vistas relacionadas (Pablo Mediano).

## Quinta iteración - 2025-05-09

- La implementación de servicios REST y conexiones asíncronas para intercambio de datos con servidor lo tenemos gracias al trabajo dirigido ya que lo hemos implementado en el trabajo.
  Nuestro trabajo dirigido es Uso del API HTML5 Server-Side Events entre javascript y JakartaEE 10, para ello hemos hecho que cada vez que se registre un libro, comentario o solicitud, se mande una
  notificación al resto de usurios de que el usuario X ha registrado/hecho un libro/solicitud/comentario.


### Added

- ``libro.js`` para validar dinámicamente el formulario en el cliente (Mario Martínez)
- Carpeta rest con la clase ``SseResource.java``  para guardar la conexión con el cliente (Mario Martínez)
- Carpeta service con la clase ``NotificacionService.java`` para enviar mensaje al servidor (Mario Martínez)
- ``RestApplication.java`` para que JAX-RS arranque en /api (Mario Martínez)
- ``solicitud.js`` para validar dinámicamente el formulario en el cliente (Pablo Mediano)
- Implementado uso de JS en cliente para validación de datos y modificación del DOM con servicios REST en el formulario de ``exchangeRequest.xthml`` (Pablo Mediano)
- Integrado proyecto de _**TEORÍA**_ en la clase solicitud (notificaciones) (Pablo Mediano)
- Implementado uso de JS en cliente para validación de datos y modificación del DOM con servicios REST en el formulario de ``updateRequest.xthml`` (Pablo Mediano)
- Vista ``contactar.xhtml`` para que los usuarios puedan contactar entre sí para intercambiar libros (Pablo Mediano)
- Función de copiar correo mediante un botón en ``contactar.xhtml`` (Pablo Mediano)
- ``comentario.js`` para validar dinámicamente el formulario en el cliente (Maria Lucia Gomez)
- Integrado proyecto de *TEORÍA* en la clase comentario (notificaciones) (Maria Lucia Gomez)
- Esquema MVC del proyecto (Maria Lucia Gomez)



### Changed

- Añadido código para descargar biblioteca jQuery en ``index.xhtml`` (Mario Martínez)
- Formulario de ``registrarLibro.xhtml`` para poder validar con ``libro.js`` (Mario Martínez)
- Método crea de ``LibroController.java`` para añadir atributo que envía el mensaje al servidor (Mario Martínez)
- Añadida dependencia de glassfish a ``pom.xml`` (Mario Martínez)
- Formulario de ``exchangeRequest.xhtml`` para poder validar con ``solicitud.js`` (Pablo Mediano)
- Método crea de ``SolicitudController.java`` para añadir atributo que envía el mensaje al servidor (Pablo Mediano)
- Método guardarComentario de ``ComentarioController.java`` para añadir atributo que envía el mensaje al servidor (Maria Lucia Gomez)
- Formulario de ``registrarComentario.xhtml`` y ``editaComentario.xhtml``para poder validar con ``comentario.js`` (Maria Lucia Gomez)
