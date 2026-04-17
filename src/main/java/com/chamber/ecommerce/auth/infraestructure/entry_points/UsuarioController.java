package com.chamber.ecommerce.auth.infraestructure.entry_points;

import com.chamber.ecommerce.auth.domain.model.Usuario;
import com.chamber.ecommerce.auth.domain.model.usecase.UsuarioUseCase;
import com.chamber.ecommerce.auth.infraestructure.driver_adapters.jpa_repository.UsuarioData;
import com.chamber.ecommerce.auth.infraestructure.entry_points.dto.LoginRequest;
import com.chamber.ecommerce.auth.infraestructure.mapper.UsuarioMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/ecommerce/usuario")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioUseCase usuarioUseCase;
    private final UsuarioMapper usuarioMapper;

    @PostMapping("/save")
    public ResponseEntity<Usuario> saveUsuario(@RequestBody UsuarioData usuarioData) {
        Usuario usuario = usuarioMapper.toUsuario(usuarioData);
        Usuario usuarioValidadoGuardado = usuarioUseCase.guardarUsuario(usuario);
        if (usuarioValidadoGuardado != null) {
            return new ResponseEntity<>(usuarioValidadoGuardado,HttpStatus.OK);
        }

        return new ResponseEntity<>(usuarioValidadoGuardado, HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/{cedula}")
    public ResponseEntity<Usuario> buscarById(@PathVariable String cedula) {
        Usuario usuario = usuarioUseCase.buscarUsuario(cedula);
        if (usuario != null) {
            return new ResponseEntity<>(usuario, HttpStatus.OK);
        }

        return new ResponseEntity<>(usuario, HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        boolean loginExitoso = usuarioUseCase.login(loginRequest.getEmail(), loginRequest.getPassword());
        if (loginExitoso) {
            return new ResponseEntity<>("Login exitoso", HttpStatus.OK);
        }

        return new ResponseEntity<>("Credenciales invalidas", HttpStatus.UNAUTHORIZED);
    }

    @DeleteMapping("/{cedula}")
    public ResponseEntity<String> deleteById(@PathVariable String cedula) {
        try {
            usuarioUseCase.eliminarUsuario(cedula);
            return new ResponseEntity<>("Usuario eliminado", HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>("Usuario no encontrado", HttpStatus.NOT_FOUND);
        }
    }
}
