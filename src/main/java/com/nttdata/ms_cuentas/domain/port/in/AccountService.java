package com.nttdata.ms_cuentas.domain.port.in;

import com.nttdata.ms_cuentas.domain.model.Account;
import java.util.List;
import java.util.Optional;

public interface AccountService {

    Account createAccount(Account account);

    Optional<Account> getAccountById(Long id);

    List<Account> getAllAccounts();

    Account updateAccount(Long id, Account account);

    void deleteAccount(Long id);

    // Lógica para verificar antes de crear (ej: si el número ya existe)
    boolean existsByAccountNumber(String accountNumber);
}
