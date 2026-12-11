package mx.taller.cuentas_api.repository;

import java.util.Optional;
import mx.taller.cuentas_api.model.Beneficiario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {

    Optional<Beneficiario> findByAlias(String alias);
}