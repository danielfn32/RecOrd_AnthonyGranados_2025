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

    // ✅ Insertar un nuevo pedido
    public PedidosDTO insert(@Valid PedidosDTO json) {
        if (json == null) {
            throw new IllegalArgumentException("La información del pedido no puede ser nula.");
        }
        try {
            // Convertir de DTO → Entity antes de guardar
            PedidosEntity pedido = convertirAEntity(json);
            // Guardar en la base de datos
            PedidosEntity guardado = repo.save(pedido);
            // Convertir de nuevo Entity → DTO para devolver
            return convertirADTO(guardado);
        } catch (Exception e) {
            log.error("Error al registrar el pedido: {}", e.getMessage());
            throw new RuntimeException("No se pudo registrar el pedido.");
        }
    }

    // ✅ Actualizar un pedido existente
    public PedidosDTO update(Long id, @Valid PedidosDTO json) {
        // Buscar el pedido existente (usa la entidad correcta)
        PedidosEntity existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado."));

        try {
            // Actualizar campos básicos
            existente.setCantidad(json.getCantidad());
            existente.setFechaPedido(json.getFechaPedido());
            existente.setEstado(json.getEstado());
            existente.setTotal(json.getTotal());

            // Buscar entidades relacionadas
            ClienteEntity cliente = clienteRepo.findById(json.getClienteId())
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado."));
            ProductoEntity producto = productoRepo.findById(json.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado."));

            // Establecer relaciones ManyToOne
            existente.setCliente(cliente);
            existente.setProducto(producto);

            // Guardar cambios
            PedidosEntity actualizado = repo.save(existente);

            // Convertir y devolver DTO actualizado
            return convertirADTO(actualizado);

        } catch (Exception e) {
            log.error("Error al actualizar el pedido: {}", e.getMessage());
            throw new RuntimeException("No se pudo actualizar el pedido.");
        }
    }


    // ✅ Eliminar un pedido
    // ✅ Eliminar un pedido
    public boolean delete(Long id) {
        PedidosEntity pedido = repo.findById(id).orElse(null);
        if (pedido != null) {
            repo.delete(pedido);
            return true;
        } else {
            throw new RuntimeException("Pedido no encontrado para eliminar.");
        }
    }


    // ✅ Conversión ENTITY → DTO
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

    // ✅ Conversión DTO → ENTITY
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
