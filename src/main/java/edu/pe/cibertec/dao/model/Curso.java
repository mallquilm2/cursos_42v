package edu.pe.cibertec.dao.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "curso")
public class Curso extends RepresentationModel<Curso>
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idCurso", nullable = false)
	private Integer id;
	
	@Column(name = "alumnosAct")
	private Integer alumnosAct;
	
	@Column(name = "alumnosMin")
	private Integer alumnosMin;
	
	@Column(name = "estado")
	private Integer estado;
	
	@Column(name = "fechaInicio", nullable = false)
	private LocalDate fechaInicio;
	
	@Column(name = "nomCurso", nullable = false, length = 100)
	private String nomCurso;
	
}