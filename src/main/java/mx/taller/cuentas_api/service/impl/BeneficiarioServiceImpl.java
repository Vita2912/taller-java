package mx.taller.cuentas_api.service.impl;

import java.util.List;
import mx.taller.cuentas_api.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Beneficiario;
import mx.taller.cuentas_api.repository.BeneficiarioRepository;
import mx.taller.cuentas_api.service.BeneficiarioService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BeneficiarioServiceImpl implements BeneficiarioService {

    private final BeneficiarioRepository beneficiarioRepository;

    public BeneficiarioServiceImpl(BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioRepository = beneficiarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Beneficiario> listar() {
        return beneficiarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Beneficiario buscarPorId(Long id) {
        return beneficiarioRepository.findById(id)
                .orElseThrow(() -> new BeneficiarioNoEncontradoException(id));
    }

    @Override
    public Beneficiario crear(String alias, String numeroCuentaDestino) {
        validarCuentaDestino(numeroCuentaDestino);
        if (alias == null || alias.isBlank()) {
            throw new DatoInvalidoException("El alias es obligatorio");
        }
        return beneficiarioRepository.save(new Beneficiario(alias.trim(), numeroCuentaDestino));
    }

    @Override
    public Beneficiario actualizar(Long id, String alias, String numeroCuentaDestino, Boolean activo) {
        Beneficiario actual = buscarPorId(id);
        if (numeroCuentaDestino != null) {
            validarCuentaDestino(numeroCuentaDestino);
            actual.setNumeroCuentaDestino(numeroCuentaDestino);
        }
        if (alias != null) {
            if (alias.isBlank()) {
                throw new DatoInvalidoException("El alias es obligatorio");
            }
            actual.setAlias(alias.trim());
        }
        if (activo != null) {
            actual.setActivo(activo);
        }
        return beneficiarioRepository.save(actual);
    }

    @Override
    public void eliminar(Long id) {
        Beneficiario actual = buscarPorId(id);
        beneficiarioRepository.delete(actual);
    }

    private void validarCuentaDestino(String numeroCuentaDestino) {
        if (numeroCuentaDestino == null || !numeroCuentaDestino.matches("\\d{10}")) {
            throw new DatoInvalidoException("La cuenta destino debe tener exactamente 10 dígitos");
        }
    }
}