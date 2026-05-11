package com.chamber.ecommerce.auth.domain.model.usecase;

import com.chamber.ecommerce.auth.domain.model.Usuario;
import com.chamber.ecommerce.auth.domain.model.gateway.SecurityGateway;
import com.chamber.ecommerce.auth.domain.model.gateway.UsuarioGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UsuarioUseCase {
    private final UsuarioGateway usuarioGateway;
    private final SecurityGateway securityGateway;

    public Usuario guardarUsuario(Usuario usuario) {
        if (usuario.getEmail() == null || usuario.getPassword() == null || usuario.getEmail().isBlank() || usuario.getPassword().isBlank()) {
            throw new NullPointerException("Email o password no puede ser nulo");
        }
        usuario.setPassword(securityGateway.encrypt(usuario.getPassword()));
        return usuarioGateway.guardarUsuario(usuario);
    }

    public Usuario buscarUsuario(String cedula) {
        try {
            return usuarioGateway.buscarUsuario(cedula);
        } catch (RuntimeException e) {
            System.out.println("Usuario no encontrado");
            Usuario usuarioVacio = new Usuario();
            return usuarioVacio;
        }
    }

    public boolean login(String email, String password) {
        if (email == null || password == null || email.isBlank() || password.isBlank()) {
            return false;
        }
        Usuario usuario = usuarioGateway.buscarPorEmail(email);
        if (usuario == null || usuario.getPassword() == null) {
            return false;
        }
        return securityGateway.matches(password, usuario.getPassword());
    }

    public void eliminarUsuario(String cedula) {
        try {
            usuarioGateway.eliminarUsuario(cedula);
        } catch (RuntimeException e) {
            System.out.println("Usuario no encontrado");
        }
    }
}
