package com.example.Producat_Service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name ="products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String productName;
    private double amount;
    private int stock;
}