package daw.app.security;

import daw.app.model.Usuario;
import daw.app.model.dao.IUsuarioDAO;
import daw.app.model.dao.DAOJpa;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.security.enterprise.identitystore.CredentialValidationResult;
import jakarta.security.enterprise.identitystore.IdentityStore;


import java.util.HashSet;
import java.util.Set;

@ApplicationScoped
public class UsuarioIdentityStore implements IdentityStore {

    @Inject
    @DAOJpa
    private IUsuarioDAO usuarioDAO;

    @Override
    public CredentialValidationResult validate(jakarta.security.enterprise.credential.Credential credential) {
        if (credential instanceof UsernamePasswordCredential upc) {
            String username = upc.getCaller();
            String password = upc.getPasswordAsString();

            Usuario usuario = usuarioDAO.buscarPorNombreUsuario(username);
            if (usuario != null && usuario.getContrasena().equals(password)) {
                // Asignamos el grupo "USUARIOS" por defecto
                return new CredentialValidationResult(username, Set.of("USUARIOS"));
            }
        }

        return CredentialValidationResult.INVALID_RESULT;
    }
}

