package com.example.RecOrd_AnthonyGranados_20240437_2B.Entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;


@Getter
@Setter
@Entity
@Table(name = "CLIENTES")
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = " seq_cliente ")
    @SequenceGenerator(sequenceName = " seq_cliente ", name = " seq_cliente ", allocationSize = 1)
    @Column(name = "CLIENTE_ID")
    private Long clienteId;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "TELEFONO")
    private String telefono;

    @Column(name = "FECHA_REGISTRO")
    private Date fechaRegistro;

    @Column(name = "ACTIVO")
    private String activo;

    // Relación OneToMany con Pedido
    @OneToMany(mappedBy = "cliente")
    private List<PedidosEntity> pedidos;
}
