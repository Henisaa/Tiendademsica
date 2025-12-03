package com.example.microservicio_ventas.controller;

import com.example.microservicio_ventas.model.Sale;
import com.example.microservicio_ventas.repository.SaleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {
    @Autowired
    private SaleRepository saleRepository;

    @PostMapping
    public ResponseEntity<Sale> registerSale(@RequestBody Sale sale) {
        sale.setDate(LocalDateTime.now());
        Sale savedSale = saleRepository.save(sale);
        return ResponseEntity.ok(savedSale);
    }

    @GetMapping
    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<Sale> getSalesByUser(@PathVariable Integer userId) {
        return saleRepository.findByUserId(userId);
    }

}
