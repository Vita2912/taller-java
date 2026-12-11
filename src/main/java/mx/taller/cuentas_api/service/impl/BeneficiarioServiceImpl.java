package mx.taller.cuentas_api.service.impl;

import java.util.List;
import mx.taller.cuentas_api.model.Beneficiario;
import mx.taller.cuentas_api.repository.BeneficiarioRepository;
import mx.taller.cuentas_api.service.BeneficiarioService;
import org.springframework.stereotype.Service;

@Service
public class BeneficiarioServiceImpl implements BeneficiarioService {

    private final BeneficiarioRepository beneficiarioRepository;

    public BeneficiarioServiceImpl(BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioRepository = beneficiarioRepository;
    }

    @Override
    public List<Beneficiario> listar() {
        return List.of();
    }

    @Override
    public Beneficiario buscarPorId(Long id) {
        return null;
    }

    @Override
    public Beneficiario crear(String alias, String numeroCuentaDestino) {
        return null;
    }

    @Override
    public Beneficiario actualizar(Long id, String alias, String numeroCuentaDestino, Boolean activo) {
        return null;
    }

    @Override
    public void eliminar(Long id) {
    }
}