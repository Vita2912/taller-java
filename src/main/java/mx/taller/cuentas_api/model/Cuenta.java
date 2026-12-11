package mx.taller.cuentas_api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import mx.taller.cuentas_api.enums.EstatusCuenta;
import mx.taller.cuentas_api.exception.CuentaBloqueadaException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.exception.MontoInvalidoException;
import mx.taller.cuentas_api.exception.SaldoInsuficienteException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cuentas")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numero;

    private String titular;

    @Column(precision = 15, scale = 2)
    private BigDecimal saldo;

    @Enumerated(EnumType.STRING)
    private EstatusCuenta estatus;

    public Cuenta(String numero, String titular, BigDecimal saldoInicial) {
        validarTitular(titular);
        if (saldoInicial == null || saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }

        this.numero = numero;
        this.titular = titular.trim();
        this.saldo = saldoInicial;
        this.estatus = EstatusCuenta.ACTIVA;
    }

    public void actualizarTitular(String nuevoTitular) {
        validarTitular(nuevoTitular);
        this.titular = nuevoTitular.trim();
    }

    private void validarTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }
    }

    public void abonar(BigDecimal monto) {
        validarCuentaActiva("abonos");
        validarMontoPositivo(monto);
        this.saldo = this.saldo.add(monto);
    }

    public void cargar(BigDecimal monto) {
        validarCuentaActiva("cargos");
        validarMontoPositivo(monto);
        if (this.saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente para realizar el cargo");
        }
        this.saldo = this.saldo.subtract(monto);
    }

    private void validarCuentaActiva(String operacion) {
        if (this.estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException("La cuenta está bloqueada y no acepta " + operacion);
        }
    }

    private void validarMontoPositivo(BigDecimal monto) {
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new MontoInvalidoException("El monto debe ser mayor que cero");
        }
    }

    public void bloquear() {
        this.estatus = EstatusCuenta.BLOQUEADA;
    }

    public void desbloquear() {
        this.estatus = EstatusCuenta.ACTIVA;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public EstatusCuenta getEstatus() {
        return estatus;
    }
}