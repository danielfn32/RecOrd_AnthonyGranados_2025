package com.example.RecOrd_AnthonyGranados_20240437_2B.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter
@Entity
@Table(name = "PEDIDOS")
public class PedidosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_pedido")
    @SequenceGenerator(sequenceName = "seq_pedido", name = "seq_pedido", allocationSize = 1)
    @Column(name = "PEDIDO_ID")
    private Long pedidoId;

    @Column(name = "CANTIDAD")
    private Long cantidad;


    @Column(name = "FECHA_PEDIDO")
    private Date fechaPedido;

    @Column(name = "ESTADO")
    private String estado;

    @Column(name = "TOTAL")
    private Double total;


    @ManyToOne
    @JoinColumn(name = "CLIENTE_ID")
    private ClienteEntity cliente;

    @ManyToOne
    @JoinColumn(name = "PRODUCTO_ID")
    private ProductoEntity producto;

}
