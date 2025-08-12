package com.flight_service.repository;

import com.flight_service.entity.Airlines;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AirlinesRepository extends JpaRepository<Airlines, Long> {

    boolean existsByName(String name);
    boolean existsByCode(String code);
}