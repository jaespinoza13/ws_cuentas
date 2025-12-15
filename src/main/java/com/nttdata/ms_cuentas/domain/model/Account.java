package com.nttdata.ms_cuentas.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

// Asegúrate de tener Lombok en tu pom.xml para usar @Getter, @Setter y @Builder
@Getter
@Setter
@Builder
public class Account {

    private Long id;
    private String accountNumber;
    private Double balance;
    private String accountType; // Ej: AHORROS, CORRIENTE
    private Long clientId;
    private Boolean status; // Estado activo o inactivo

    // Constructor vacío
    public Account() {}

    // Constructor con todos los campos (para @Builder)
    public Account(Long id, String accountNumber, Double balance, String accountType, Long clientId, Boolean status) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
        this.clientId = clientId;
        this.status = status;
    }
}