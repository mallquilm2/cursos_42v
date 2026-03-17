package edu.pe.cibertec.services;

import edu.pe.cibertec.dao.model.Curso;
import edu.pe.cibertec.dao.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService
{
	@Autowired
	private CursoRepository cursoRepository;
	
	
	public List<Curso> getAllCursos()
	{
		List<Curso> cursos = cursoRepository.findAll();
		return cursos;
	}
	
	public Curso getCurso (int id)
	{
		Curso curso = cursoRepository.getCursoById(id);
		return curso;
	}
	
	public void saveCurso ( Curso curso )
	{
		cursoRepository.save(curso);
	}
	
	
	public void removeCurso ( int id )
	{
		cursoRepository.deleteById(id);
	}
}
