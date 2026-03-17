package edu.pe.cibertec.restcontroller;

import edu.pe.cibertec.dao.model.Curso;
import edu.pe.cibertec.dto.model.ErrorDTO;
import edu.pe.cibertec.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class CursoController
{
	@Autowired
	private CursoService cursoService;
	
	@ExceptionHandler({Exception.class})
	private ResponseEntity manejadorExcepciones()
	{
		ErrorDTO errorDTO = new ErrorDTO(HttpStatus.CONFLICT.toString(),
			"Problema Interno",
			"Ha ocurrido un error en la aplicación verifique su respuesta");
		return ResponseEntity.status(HttpStatus.CONFLICT).body(errorDTO);
	}
	
	@GetMapping(value = {"/cursos", "/cursos/"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public List<Curso> getAllCursos()
	{
		return cursoService.getAllCursos();
	}
	
	@GetMapping(value = {"/cursos/{id}", "/cursos/{id}/"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public Curso getCurso(@PathVariable(value = "id") Integer id)
	{
		try
		{
			Curso rpta = cursoService.getCurso(id);
			rpta.add(linkTo(methodOn(CursoController.class).getCurso(id)).withSelfRel());
			//rpta.add(linkTo(methodOn(MyClass.class).MetodoDeMyClase(params)).withRel("Alumnos"));
			return rpta;
		}
		catch (java.util.NoSuchElementException e)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado");
		}
	}
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping(value = {"/cursos", "/cursos/"})
	public void saveCurso(@RequestBody Curso curso)
	{
		try
		{
			cursoService.saveCurso(curso);
		}
		catch (Exception e)
		{
			throw new ResponseStatusException(
				HttpStatus.UNPROCESSABLE_ENTITY,
				"Cursos no pudo ser creado",
				null);
		}
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping(value = {"/cursos/{id}", "/cursos/{id}/"})
	public void removeCurso(@PathVariable(value = "id") Integer id)
	{
		cursoService.removeCurso(id);
	}
	
	
}
