package com.example.RecOrd_AnthonyGranados_20240437_2B.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "PRODUCTOS")
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_producto")
    @SequenceGenerator(name = "seq_producto", sequenceName = "SEQ_PRODUCTO", allocationSize = 1)
    @Column(name = "PRODUCTO_ID")
    private Long productoId;

    @NotBlank
    @Column(name = "NOMBRE")
    private String nombre;

    @NotBlank
    @Column(name = "DESCRIPCION")
    private String descripcion;

    @NotBlank
    @Column(name = "PRECIO")
    private Double precio;


    @NotBlank
    @Column(name = "STOCK")
    private Integer stock;

    @NotBlank
    @Column(name = "CATEGORIA")
    private String categoria;

    @Column(name = "FECHA_CREACION")
    private Date fechaCreacion;

    @OneToMany(mappedBy = "producto")
    private List<PedidosEntity> pedidos;
}
