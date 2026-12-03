package mx.taller.cuentas_api;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import mx.taller.cuentas_api.service.NumeroCuentaService;
import mx.taller.cuentas_api.service.impl.NumeroCuentaServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class NumeroCuentaServiceContextTest {

    private final NumeroCuentaService numeroCuentaService;

    @Autowired
    NumeroCuentaServiceContextTest(NumeroCuentaService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }
    @Test
    void beanExisteYEsInstanciaDeImplementacion() {
        assertNotNull(numeroCuentaService);
        assertInstanceOf(NumeroCuentaServiceImpl.class, numeroCuentaService);
    }
    @Test
    void beanDevuelveNumeroDeDiezDigitos() {
        String numero = numeroCuentaService.siguiente();
        assertTrue(numero.matches("\\d{10}"), "Debe tener exactamente 10 dígitos: " + numero);
    }
}