package com.example.RecOrd_AnthonyGranados_20240437_2B.Models.Dto;

import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PedidosDTO {

    private Long pedidoId;

    @NotNull(message = "La cantidad no puede ser nula.")
    @Positive(message = "La cantidad debe ser mayor que cero.")
    private Long cantidad;

    @NotNull(message = "La fecha del pedido es obligatoria.")
    private Date fechaPedido;

    @NotBlank(message = "El estado del pedido es obligatorio.")
    private String estado;

    @NotNull(message = "El total no puede ser nulo.")
    @PositiveOrZero(message = "El total debe ser un valor positivo o cero.")
    private Double total;

    @NotNull(message = "Debe especificarse el cliente.")
    private Long clienteId;

    @NotNull(message = "Debe especificarse el producto.")
    private Long productoId;
}
