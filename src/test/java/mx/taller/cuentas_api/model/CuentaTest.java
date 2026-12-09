package mx.taller.cuentas_api.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;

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
    @DisplayName("Ciclo 1: Crea una cuenta con número, titular y saldo inicial con principios de cuenta validos")
    void deberiaCrearCuentaConDatosValidos() {
        assertAll(
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Ana López", cuenta.getTitular()),
            () -> assertTrue(cuenta.getSaldo().compareTo(new BigDecimal("500.00")) == 0)
        );
    }

    @Test
    @DisplayName("Ciclo 2 (R1): Rechaza titular nulo o vacío")
    void deberiaRechazarTitularInvalido() {
        assertAll(
            () -> assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta("1000000001", null, new BigDecimal("100.00"))
            ),
            () -> assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta("1000000001", "   ", new BigDecimal("100.00"))
            )
        );
    }
    @Test
    @DisplayName("Ciclo 3 (R1): saldo inicial negativo lanza MontoInvalidoException")
    void saldoInicialNegativoLanzaMontoInvalidoException() {
        assertThrows(
            MontoInvalidoException.class,
            () -> new Cuenta("1000000000", "Ana López", new BigDecimal("-0.01"))
        );
    }

}
