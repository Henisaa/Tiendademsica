package com.example.microservicio_ventas.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "sale_items")
@Data
public class SaleItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer productId; 
    private String productTitle; 
    private Integer quantity;
    private Double price; 
}

