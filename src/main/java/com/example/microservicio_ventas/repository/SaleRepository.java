package com.example.microservicio_ventas.repository;

import com.example.microservicio_ventas.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Integer> {
    List<Sale> findByUserId(Integer userId);
}