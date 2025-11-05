package com.example.RecOrd_AnthonyGranados_20240437_2B.Repository;

import com.example.RecOrd_AnthonyGranados_20240437_2B.Entities.PedidosEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidosRepository extends JpaRepository <PedidosEntity, Long>{
   @Override
    Page<PedidosEntity> findAll(Pageable pageable);

}
