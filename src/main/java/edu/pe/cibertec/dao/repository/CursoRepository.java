package edu.pe.cibertec.dao.repository;

import edu.pe.cibertec.dao.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Integer>
{
	Curso getCursoById(Integer id);
}
