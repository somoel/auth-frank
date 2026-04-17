package com.chamber.ecommerce.auth.domain.model.usecase;

import com.chamber.ecommerce.auth.domain.model.Usuario;
import com.chamber.ecommerce.auth.domain.model.gateway.UsuarioGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UsuarioUseCase {
    private final UsuarioGateway usuarioGateway;

    public Usuario guardarUsuario(Usuario usuario) {
        if (usuario.getEmail() == null || usuario.getPassword() == null) {
            throw new NullPointerException("Email o password no puede ser nulo");
        }
        Usuario usuarioExistente = usuarioGateway.guardarUsuario(usuario);
        return usuarioExistente;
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
        Usuario usuario = usuarioGateway.buscarPorEmailYPassword(email, password);
        return usuario != null;
    }

    public void eliminarUsuario(String cedula) {
        try {
            usuarioGateway.eliminarUsuario(cedula);
        } catch (RuntimeException e) {
            System.out.println("Usuario no encontrado");
        }
    }
}
