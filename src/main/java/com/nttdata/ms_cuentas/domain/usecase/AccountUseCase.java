package com.nttdata.ms_cuentas.domain.usecase;

import com.nttdata.ms_cuentas.domain.model.Account;
import com.nttdata.ms_cuentas.domain.port.in.AccountService;
import com.nttdata.ms_cuentas.domain.port.out.AccountPersistencePort;
import java.util.List;
import java.util.Optional;

// Anotación para indicar que es un Bean de servicio de Spring
public class AccountUseCase implements AccountService {

    private final AccountPersistencePort accountPersistencePort;

    // Inyección de dependencia del puerto de persistencia (Infrastructure)
    public AccountUseCase(AccountPersistencePort accountPersistencePort) {
        this.accountPersistencePort = accountPersistencePort;
    }

    @Override
    public Account createAccount(Account account) {
        // 🚨 LÓGICA DE NEGOCIO: Ejemplo de validación antes de guardar
        if (accountPersistencePort.findByAccountNumber(account.getAccountNumber()).isPresent()) {
            // Manejo de error: la cuenta ya existe
            throw new IllegalArgumentException("El número de cuenta ya está registrado.");
        }
        account.setStatus(true); // Siempre activa por defecto al crear
        return accountPersistencePort.save(account);
    }

    @Override
    public Optional<Account> getAccountById(Long id) {
        return accountPersistencePort.findById(id);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountPersistencePort.findAll();
    }

    @Override
    public Account updateAccount(Long id, Account updatedAccount) {
        Optional<Account> existingAccountOpt = accountPersistencePort.findById(id);

        if (existingAccountOpt.isPresent()) {
            Account existingAccount = existingAccountOpt.get();

            // Lógica de actualización: solo se permite cambiar el tipo y el estado
            existingAccount.setAccountType(updatedAccount.getAccountType());
            existingAccount.setStatus(updatedAccount.getStatus());
            // No se permite cambiar el saldo o el número de cuenta directamente

            return accountPersistencePort.save(existingAccount);
        }
        // Manejo de error: Cuenta no encontrada
        throw new IllegalArgumentException("Cuenta con ID " + id + " no encontrada para actualizar.");
    }

    @Override
    public void deleteAccount(Long id) {
        // LÓGICA DE NEGOCIO: Se puede cambiar el estado a inactivo en lugar de borrar
        Optional<Account> accountOpt = accountPersistencePort.findById(id);
        if (accountOpt.isPresent()) {
            Account account = accountOpt.get();
            account.setStatus(false); // Inactivar
            accountPersistencePort.save(account);
        } else {
            throw new IllegalArgumentException("Cuenta con ID " + id + " no encontrada para inactivar.");
        }
    }

    @Override
    public boolean existsByAccountNumber(String accountNumber) {
        return accountPersistencePort.findByAccountNumber(accountNumber).isPresent();
    }
}