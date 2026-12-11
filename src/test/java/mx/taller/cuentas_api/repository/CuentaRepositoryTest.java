package mx.taller.cuentas_api.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.Optional;
import mx.taller.cuentas_api.model.Cuenta;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager entityManager;

    @Autowired
    CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager entityManager) {
        this.cuentaRepository = cuentaRepository;
        this.entityManager = entityManager;
    }

    @Test
    void guardarCuentaAsignaId() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));

        Cuenta guardada = cuentaRepository.save(cuenta);

        assertNotNull(guardada.getId());
    }

    @Test
    void buscarPorIdDespuesDeFlushYClearDevuelveCuenta() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        Cuenta guardada = cuentaRepository.saveAndFlush(cuenta);
        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> encontrada = cuentaRepository.findById(guardada.getId());

        assertTrue(encontrada.isPresent());
        assertEquals("1000000000", encontrada.get().getNumero());
        assertEquals("Ana López", encontrada.get().getTitular());
        assertEquals(0, new BigDecimal("100.00").compareTo(encontrada.get().getSaldo()));
        assertNotNull(encontrada.get().getEstatus());
    }

    @Test
    void buscarPorNumeroEncuentraExistenteYDevuelveVacioSiNoExiste() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuentaRepository.save(cuenta);
        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> existente = cuentaRepository.findByNumero("1000000000");
        Optional<Cuenta> inexistente = cuentaRepository.findByNumero("9999999999");

        assertTrue(existente.isPresent());
        assertEquals("Ana López", existente.get().getTitular());
        assertTrue(inexistente.isEmpty());
    }

    @Test
    void eliminarCuentaPorIdLaQuitaDeLaBase() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("0.00"));
        Cuenta guardada = cuentaRepository.saveAndFlush(cuenta);
        entityManager.flush();
        entityManager.clear();

        cuentaRepository.deleteById(guardada.getId());
        entityManager.flush();
        entityManager.clear();

        assertTrue(cuentaRepository.findById(guardada.getId()).isEmpty());
    }
} 