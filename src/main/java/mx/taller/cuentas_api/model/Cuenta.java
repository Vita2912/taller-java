package mx.taller.cuentas_api.model;

import java.math.BigDecimal;

public class Cuenta {

    private final String numero;
    private final String titular;
    private final BigDecimal saldo;

    public Cuenta(String numero, String titular, BigDecimal saldoInicial) {
        this.numero = numero;
        this.titular = titular;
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