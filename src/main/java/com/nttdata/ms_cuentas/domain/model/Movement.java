package com.nttdata.ms_cuentas.domain.model;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Movement {

    private Long id;
    private LocalDateTime date;
    private String movementType; // "DEBITO" o "CREDITO"
    private BigDecimal value;    // El valor que se deposita o retira
    private BigDecimal balance;  // Campo CLAVE: Saldo resultante DESPUÉS del movimiento
    private String accountNumber; // Referencia a la cuenta a la que pertenece
}
