package edu.pe.cibertec.dao.repository;

import edu.pe.cibertec.dao.entity.AuditoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(path = "auditoria")
public interface AuditoriaRepository extends JpaRepository<AuditoriaEntity,Integer> {

    List<AuditoriaEntity> findByOperacionContains(@Param("operacion") String opera);

}
