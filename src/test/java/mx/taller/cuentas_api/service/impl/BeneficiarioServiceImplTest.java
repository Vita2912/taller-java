package mx.taller.cuentas_api.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import mx.taller.cuentas_api.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Beneficiario;
import mx.taller.cuentas_api.repository.BeneficiarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BeneficiarioServiceImplTest {

    @Mock
    private BeneficiarioRepository beneficiarioRepository;

    @InjectMocks
    private BeneficiarioServiceImpl beneficiarioService;

    @Test
    void crearConCuentaValidaGuardaActivo() {
        when(beneficiarioRepository.save(any(Beneficiario.class))).thenAnswer(inv -> {
            Beneficiario b = inv.getArgument(0);
            b.setId(1L);
            return b;
        });

        Beneficiario creado = beneficiarioService.crear("Mamá", "1234567890");

        assertNotNull(creado.getId());
        assertEquals("Mamá", creado.getAlias());
        assertEquals("1234567890", creado.getNumeroCuentaDestino());
        assertTrue(creado.isActivo());
        verify(beneficiarioRepository).save(any(Beneficiario.class));
    }

    @Test
    void crearConCuentaInvalidaFalla() {
        assertThrows(DatoInvalidoException.class,
                () -> beneficiarioService.crear("Mamá", "12345"));

        verify(beneficiarioRepository, never()).save(any());
    }

    @Test
    void buscarPorIdExistenteRegresaBeneficiario() {
        Beneficiario b = new Beneficiario("Mamá", "1234567890");
        b.setId(1L);
        when(beneficiarioRepository.findById(1L)).thenReturn(Optional.of(b));

        Beneficiario encontrado = beneficiarioService.buscarPorId(1L);

        assertEquals(1L, encontrado.getId());
        assertEquals("Mamá", encontrado.getAlias());
    }

    @Test
    void buscarPorIdInexistenteFalla() {
        when(beneficiarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BeneficiarioNoEncontradoException.class,
                () -> beneficiarioService.buscarPorId(99L));
    }
}