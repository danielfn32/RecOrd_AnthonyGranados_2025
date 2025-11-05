package com.example.RecOrd_AnthonyGranados_20240437_2B.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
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

    @NotBlank
    @Column(name = "CANTIDAD")
    private Long cantidad;

    @NotBlank
    @Column(name = "FECHA_PEDIDO")
    private Date fechaPedido;

    @NotBlank
    @Column(name = "ESTADO")
    private String estado;

    @NotBlank
    @Column(name = "TOTAL")
    private Double total;


    @ManyToOne
    @JoinColumn(name = "CLIENTE_ID")
    private ClienteEntity cliente;

    @ManyToOne
    @JoinColumn(name = "PRODUCTO_ID")
    private ProductoEntity producto;

}
