package com.nttdata.ms_cuentas.domain.port.out;

import com.nttdata.ms_cuentas.domain.model.Account;
import java.util.List;
import java.util.Optional;

public interface AccountPersistencePort {

    Account save(Account account);

    Optional<Account> findById(Long id);

    List<Account> findAll();

    void deleteById(Long id);

    // Método específico para tu lógica de negocio
    Optional<Account> findByAccountNumber(String accountNumber);
}