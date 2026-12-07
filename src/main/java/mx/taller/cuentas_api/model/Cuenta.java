package mx.taller.cuentas_api.model;

import java.math.BigDecimal;
import mx.taller.cuentas_api.exception.DatoInvalidoException;

public class Cuenta {

    private final String numero;
    private final String titular;
    private final BigDecimal saldo;

    public Cuenta(String numero, String titular, BigDecimal saldoInicial) {
        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }

        this.numero = numero;
        this.titular = titular.trim();
        this.saldo = saldoInicial;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }
}