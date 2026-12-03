package mx.taller.cuentas_api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas_api.service.impl.NumeroCuentaServiceImpl;

class NumeroCuentaServiceImplTest {

    private NumeroCuentaServiceImpl servicio;

    @BeforeEach
    void setUp() {
        servicio = new NumeroCuentaServiceImpl();
    }

    @Test
    void generaNumeroDeDiezDigitos() {
        String numero = servicio.siguiente();
        assertTrue(numero.matches("\\d{10}"), "Debe tener exactamente 10 dígitos: " + numero);
    }

    @Test
    void dosLlamadasSeguidasDanNumerosDistintosYConsecutivos() {
        long primero = Long.parseLong(servicio.siguiente());
        long segundo = Long.parseLong(servicio.siguiente());

        assertNotEquals(primero, segundo);
        assertEquals(primero + 1, segundo);
    }
}