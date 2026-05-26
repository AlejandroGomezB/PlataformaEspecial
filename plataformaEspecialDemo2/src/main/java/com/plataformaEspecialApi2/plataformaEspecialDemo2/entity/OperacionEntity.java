package com.plataformaEspecialApi2.plataformaEspecialDemo2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "operacion")
@Setter
@Getter
@NoArgsConstructor
public class OperacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String operacion;
    @Column(nullable = false)
    private BigDecimal importe;
    @Column(nullable = false)
    private String cliente;
    @Column(nullable = false)
    private String referencia;
    @Column(nullable = false)
    private String estatus;
    @Column(nullable = false)
    private String secreto;
}
