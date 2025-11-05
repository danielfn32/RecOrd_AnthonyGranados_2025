package com.example.RecOrd_AnthonyGranados_20240437_2B.Controller;

import com.example.RecOrd_AnthonyGranados_20240437_2B.Models.Dto.PedidosDTO;
import com.example.RecOrd_AnthonyGranados_20240437_2B.Service.PedidosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin("*")
public class PedidosController {

    @Autowired
    private PedidosService service;

    // ✅ Obtener todos los pedidos
    @GetMapping("/getAllPedidos")
    public ResponseEntity<?> getAllPedidos() {
        try {
            List<PedidosDTO> pedidos = service.getAllPedidos();
            if (pedidos.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT)
                        .body(Map.of("status", "Sin datos", "message", "No hay pedidos registrados"));
            }
            return ResponseEntity.ok(pedidos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "status", "error",
                            "message", "Error al obtener los pedidos",
                            "detail", e.getMessage()
                    ));
        }
    }

    // ✅ Crear un nuevo pedido
    @PostMapping("/newPedido")
    public ResponseEntity<Map<String, Object>> insertPedido(@Valid @RequestBody PedidosDTO json, HttpServletRequest request) {
        try {
            PedidosDTO response = service.insert(json);
            if (response == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "Error", "Inserción incorrecta",
                        "Estatus", "Inserción incorrecta",
                        "Descripción", "Verifique los valores"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "Estado", "Completado",
                    "data", response
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "status", "error",
                            "message", "Error al registrar el pedido",
                            "detail", e.getMessage()
                    ));
        }
    }

    // ✅ Actualizar un pedido
    @PutMapping("/updatePedido/{id}")
    public ResponseEntity<?> updatePedido(
            @PathVariable Long id,
            @Valid @RequestBody PedidosDTO pedidoDTO,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }

        try {
            PedidosDTO pedidoActualizado = service.update(id, pedidoDTO);
            return ResponseEntity.ok(Map.of(
                    "status", "Completado",
                    "data", pedidoActualizado
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "status", "Error",
                            "message", "Error al actualizar el pedido",
                            "detail", e.getMessage()
                    ));
        }
    }

    // ✅ Eliminar un pedido
    @DeleteMapping("/deletePedido/{id}")
    public ResponseEntity<Map<String, Object>> deletePedido(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.ok().body(Map.of(
                    "status", "Proceso completado",
                    "message", "Pedido eliminado exitosamente"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "status", "Error",
                            "message", "Error al eliminar el pedido",
                            "detail", e.getMessage(),
                            "timestamp", Instant.now().toString()
                    ));
        }
    }
}