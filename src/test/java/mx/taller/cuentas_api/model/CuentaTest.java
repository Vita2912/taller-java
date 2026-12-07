package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CuentaTest {

    private Cuenta cuenta;

    @BeforeEach
    void setUp() {
        cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("500.00"));
    }

    @Test
    @DisplayName("Ciclo 1: Crea una cuenta con número, titular y saldo inicial")
    void deberiaCrearCuentaConDatosValidos() {
        assertAll(
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Ana López", cuenta.getTitular()),
            () -> assertTrue(cuenta.getSaldo().compareTo(new BigDecimal("500.00")) == 0)
        );
    }
}