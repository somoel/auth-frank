package com.chamber.ecommerce.auth.application;

import com.chamber.ecommerce.auth.domain.model.gateway.UsuarioGateway;
import com.chamber.ecommerce.auth.domain.model.usecase.UsuarioUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class useCaseConfig {
    @Bean
    public UsuarioUseCase usuarioUseCase(UsuarioGateway usuarioGateway) {
        return new UsuarioUseCase(usuarioGateway);
    }
}
