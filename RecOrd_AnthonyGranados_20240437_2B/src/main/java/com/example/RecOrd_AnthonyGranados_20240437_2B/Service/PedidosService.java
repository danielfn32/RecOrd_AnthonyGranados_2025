package com.example.RecOrd_AnthonyGranados_20240437_2B.Service;

import com.example.RecOrd_AnthonyGranados_20240437_2B.Entities.ClienteEntity;
import com.example.RecOrd_AnthonyGranados_20240437_2B.Entities.PedidosEntity;
import com.example.RecOrd_AnthonyGranados_20240437_2B.Entities.ProductoEntity;
import com.example.RecOrd_AnthonyGranados_20240437_2B.Models.Dto.PedidosDTO;
import com.example.RecOrd_AnthonyGranados_20240437_2B.Repository.ClienteRepository;
import com.example.RecOrd_AnthonyGranados_20240437_2B.Repository.PedidosRepository;
import com.example.RecOrd_AnthonyGranados_20240437_2B.Repository.ProductoRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class PedidosService {

    @Autowired
    private PedidosRepository repo;

    @Autowired
    private ClienteRepository clienteRepo;

    @Autowired
    private ProductoRepository productoRepo;


    public List<PedidosDTO> getAllPedidos() {
        try {
            List<PedidosEntity> pedidos = repo.findAll();
            return pedidos.stream()
                    .map(this::convertirADTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error al obtener pedidos: {}", e.getMessage());
            throw new RuntimeException("Error al obtener la lista de pedidos.");
        }
    }


    public PedidosDTO insert(@Valid PedidosDTO json) {
        if (json == null) {
            throw new IllegalArgumentException("La información del pedido no puede ser nula.");
        }
        try {
            PedidosEntity pedido = convertirAEntity(json);
            PedidosEntity guardado = repo.save(pedido);
            return convertirADTO(guardado);
        } catch (Exception e) {
            log.error("Error al registrar el pedido: {}", e.getMessage());
            throw new RuntimeException("No se pudo registrar el pedido.");
        }
    }


    public PedidosDTO update(Long id, @Valid PedidosDTO json) {
        PedidosEntity existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado."));

        try {

            existente.setCantidad(json.getCantidad());
            existente.setFechaPedido(json.getFechaPedido());
            existente.setEstado(json.getEstado());
            existente.setTotal(json.getTotal());


            ClienteEntity cliente = clienteRepo.findById(json.getClienteId())
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado."));
            ProductoEntity producto = productoRepo.findById(json.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado."));


            existente.setCliente(cliente);
            existente.setProducto(producto);

            PedidosEntity actualizado = repo.save(existente);

            return convertirADTO(actualizado);

        } catch (Exception e) {
            log.error("Error al actualizar el pedido: {}", e.getMessage());
            throw new RuntimeException("No se pudo actualizar el pedido.");
        }
    }


    public boolean delete(Long id) {
        PedidosEntity pedido = repo.findById(id).orElse(null);
        if (pedido != null) {
            repo.delete(pedido);
            return true;
        } else {
            throw new RuntimeException("Pedido no encontrado para eliminar.");
        }
    }



    private PedidosDTO convertirADTO(PedidosEntity entity) {
        PedidosDTO dto = new PedidosDTO();
        dto.setPedidoId(entity.getPedidoId());
        dto.setCantidad(entity.getCantidad());
        dto.setFechaPedido(entity.getFechaPedido());
        dto.setEstado(entity.getEstado());
        dto.setTotal(entity.getTotal());
        dto.setClienteId(entity.getCliente().getClienteId());
        dto.setProductoId(entity.getProducto().getProductoId());
        return dto;
    }


    private PedidosEntity convertirAEntity(PedidosDTO dto) {
        PedidosEntity entity = new PedidosEntity();
        entity.setCantidad(dto.getCantidad());
        entity.setFechaPedido(dto.getFechaPedido());
        entity.setEstado(dto.getEstado());
        entity.setTotal(dto.getTotal());

        ClienteEntity cliente = clienteRepo.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado."));
        ProductoEntity producto = productoRepo.findById(dto.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado."));

        entity.setCliente(cliente);
        entity.setProducto(producto);

        return entity;
    }
}
