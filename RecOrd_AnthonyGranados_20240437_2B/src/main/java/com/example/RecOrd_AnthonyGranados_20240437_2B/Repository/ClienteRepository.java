package com.example.RecOrd_AnthonyGranados_20240437_2B.Repository;

import com.example.RecOrd_AnthonyGranados_20240437_2B.Entities.ClienteEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository <ClienteEntity, Long> {
    @Override
    Page<ClienteEntity> findAll(Pageable pageable);
}
