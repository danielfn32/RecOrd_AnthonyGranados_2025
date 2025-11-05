package com.example.RecOrd_AnthonyGranados_20240437_2B.Repository;

import com.example.RecOrd_AnthonyGranados_20240437_2B.Entities.PedidosEntity;
import com.example.RecOrd_AnthonyGranados_20240437_2B.Entities.ProductoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository <ProductoEntity, Long> {
    @Override
    Page<ProductoEntity> findAll(Pageable pageable);
}
