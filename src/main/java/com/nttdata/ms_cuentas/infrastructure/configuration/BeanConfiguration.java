package com.nttdata.ms_cuentas.infrastructure.configuration;

import com.nttdata.ms_cuentas.domain.port.in.AccountService;
import com.nttdata.ms_cuentas.domain.port.out.AccountPersistencePort;
import com.nttdata.ms_cuentas.domain.usecase.AccountUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    // Define el Use Case (lógica de negocio) como un Bean de Spring
    @Bean
    public AccountService accountService(AccountPersistencePort accountPersistencePort) {
        // Spring inyecta la implementación del puerto de persistencia (el JpaAdapter)
        return new AccountUseCase(accountPersistencePort);
    }
}