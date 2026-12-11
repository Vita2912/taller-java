package mx.taller.cuentas_api.service;

import java.util.List;
import mx.taller.cuentas_api.model.Beneficiario;

public interface BeneficiarioService {

    List<Beneficiario> listar();

    Beneficiario buscarPorId(Long id);

    Beneficiario crear(String alias, String numeroCuentaDestino);

    Beneficiario actualizar(Long id, String alias, String numeroCuentaDestino, Boolean activo);

    void eliminar(Long id);
}