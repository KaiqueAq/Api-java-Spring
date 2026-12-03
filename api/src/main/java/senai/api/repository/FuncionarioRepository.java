package senai.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import senai.api.entity.FuncionarioEntity;
import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<FuncionarioEntity, Long> {


    Optional<FuncionarioEntity> findByEmail(String email);
}
