package edu.pe.cibertec.dao.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "auditoria")
public class AuditoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idauditoria;

    @Column(name = "fechahora", columnDefinition = "DATETIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechahora;

    private String operacion;

}
